package br.com.brzn.controller.support;

import jakarta.servlet.http.HttpServletRequest;

/** Requisições do HTMX trazem o cabeçalho HX-Request: nelas a página devolve só o fragmento. */
public final class Htmx {

	private Htmx() {
	}

	public static boolean isHtmx(HttpServletRequest request) {
		return "true".equals(request.getHeader("HX-Request"));
	}
}
