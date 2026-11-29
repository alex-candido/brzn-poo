#!/usr/bin/env python3
"""
Gera os CSVs de organizações e locais do seed a partir de bares e pubs reais de Fortaleza no
OpenStreetMap (Overpass API). Dados © colaboradores do OpenStreetMap, licença ODbL.

Uso (da raiz do projeto):
    python3 docker/seed/fetch_osm_venues.py --limit 20 --out src/main/resources/seed

O OSM não mede fama; os locais são ordenados pelo quanto o cadastro está completo (Instagram,
telefone, horário, endereço...). Cada bar vira uma organização com um local; pontos com o mesmo
nome (filiais) ficam na mesma organização. Comodidades vêm das tags do OSM; telão e som do jogo
não existem no OSM e são atribuídos de forma determinística, só para a demonstração.
"""
import argparse
import csv
import json
import re
import time
import unicodedata
import urllib.error
import urllib.parse
import urllib.request

# servidor principal e um espelho; a Overpass às vezes responde 502/504 quando está sobrecarregada
OVERPASS = ["https://overpass-api.de/api/interpreter", "https://overpass.kumi.systems/api/interpreter"]
QUERY = """[out:json][timeout:60];
area["name"="Fortaleza"]["admin_level"="8"]->.a;
(nwr["amenity"~"^(bar|pub|biergarten)$"]["name"](area.a););
out center tags;"""

SCORED_TAGS = ["contact:instagram", "website", "contact:website", "phone", "contact:phone", "opening_hours",
               "addr:street", "addr:housenumber", "addr:suburb", "addr:postcode", "cuisine", "outdoor_seating",
               "internet_access", "wheelchair", "description"]


def slugify(text):
    ascii_text = unicodedata.normalize("NFD", text).encode("ascii", "ignore").decode()
    return re.sub(r"[^a-z0-9]+", "-", ascii_text.lower()).strip("-")


def fetch():
    data = urllib.parse.urlencode({"data": QUERY}).encode()
    last_error = None
    for attempt in range(3):
        for url in OVERPASS:
            request = urllib.request.Request(url, data=data, headers={
                "User-Agent": "brzn-poo-seed/1.0", "Accept": "application/json"})
            try:
                with urllib.request.urlopen(request, timeout=120) as response:
                    return json.load(response)["elements"]
            except urllib.error.URLError as error:
                last_error = error
        time.sleep(5 * (attempt + 1))
    raise SystemExit(f"Overpass indisponível: {last_error}")


def coordinates(element):
    if "lat" in element:
        return element["lat"], element["lon"]
    return element["center"]["lat"], element["center"]["lon"]


def instagram(tags):
    value = tags.get("contact:instagram") or ""
    handle = value.rstrip("/").split("/")[-1].lstrip("@")
    return "@" + handle if handle else ""


def amenities(tags, index):
    result = []
    if tags.get("outdoor_seating") == "yes":
        result.append("outdoor_area")
    if tags.get("internet_access") in ("wlan", "yes", "wifi"):
        result.append("wifi")
    if tags.get("wheelchair") == "yes":
        result.append("accessible")
    if "cuisine" in tags or tags.get("food") == "yes":
        result.append("food")
    if tags.get("air_conditioning") == "yes":
        result.append("air_conditioning")
    # Não existem no OSM: atribuídos de forma determinística, só para a demonstração.
    if index % 2 == 0:
        result.append("big_screen")
    if index % 3 == 0:
        result.append("game_sound")
    if index % 4 == 1:
        result.append("multiple_screens")
    return result


def venue_type(tags):
    name = tags["name"].lower()
    if "cervejaria" in name or "brew" in name:
        return "BREWERY"
    return "PUB" if tags.get("amenity") == "pub" else "BAR"


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--limit", type=int, default=20)
    parser.add_argument("--out", required=True)
    args = parser.parse_args()

    elements = [e for e in fetch()
                if all(k in e["tags"] for k in ("addr:street", "addr:suburb"))]
    elements.sort(key=lambda e: (-sum(1 for k in SCORED_TAGS if k in e["tags"]), e["tags"]["name"]))

    organizations, venues, seen = {}, [], set()
    for element in elements:
        if len(venues) >= args.limit:
            break
        tags = element["tags"]
        org_slug = slugify(tags["name"])
        slug = org_slug
        n = 2
        while slug in seen:
            slug, n = f"{org_slug}-{n}", n + 1
        seen.add(slug)
        organizations.setdefault(org_slug, tags["name"])
        lat, lng = coordinates(element)
        postcode = re.sub(r"\D", "", tags.get("addr:postcode", ""))
        venues.append({
            "organization": org_slug,
            "slug": slug,
            "name": tags["name"],
            "type": venue_type(tags),
            "street": tags["addr:street"],
            "number": tags.get("addr:housenumber", ""),
            "neighborhood": tags["addr:suburb"],
            "city": tags.get("addr:city") or "Fortaleza",
            "state": "CE",
            # o CEP é obrigatório no BRZN; sem CEP no OSM, usa o CEP genérico de Fortaleza
            "postal_code": postcode if len(postcode) == 8 else "60000000",
            "latitude": f"{lat:.6f}",
            "longitude": f"{lng:.6f}",
            "phone": tags.get("phone") or tags.get("contact:phone") or "",
            "instagram": instagram(tags),
            "amenities": "|".join(amenities(tags, len(venues))),
            "description": tags.get("description", ""),
            "osm_id": f'{element["type"]}/{element["id"]}',
        })

    with open(f"{args.out}/organizations.csv", "w", newline="", encoding="utf-8") as f:
        f.write("# Gerado por docker/seed/fetch_osm_venues.py. Dados © colaboradores do OpenStreetMap (ODbL).\n")
        writer = csv.writer(f, delimiter=";", lineterminator="\n")
        writer.writerow(["slug", "name"])
        for slug, name in organizations.items():
            writer.writerow([slug, name])

    with open(f"{args.out}/venues.csv", "w", newline="", encoding="utf-8") as f:
        f.write("# Gerado por docker/seed/fetch_osm_venues.py. Dados © colaboradores do OpenStreetMap (ODbL).\n")
        f.write("# amenities: slugs da migration V7 separados por \"|\" (telão e som do jogo são fictícios)\n")
        writer = csv.DictWriter(f, fieldnames=list(venues[0].keys()), delimiter=";", lineterminator="\n")
        writer.writeheader()
        writer.writerows(venues)

    print(f"{len(organizations)} organizações e {len(venues)} locais")
    for v in venues:
        print(f'  {v["slug"]:32} {v["type"]:8} {v["neighborhood"]:22} {v["amenities"]}')


if __name__ == "__main__":
    main()
