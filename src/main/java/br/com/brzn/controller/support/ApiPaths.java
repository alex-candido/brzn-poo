package br.com.brzn.controller.support;

/** Prefixo versionado da API. O {version} é resolvido pelo versionamento do Spring (WebConfig). */
public final class ApiPaths {

	public static final String API = "/api/{version}";

	private ApiPaths() {
	}
}
