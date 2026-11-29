package br.com.brzn.controller.web;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import br.com.brzn.dto.NavigationMenu;
import br.com.brzn.service.NavigationService;

/** Dados que todas as páginas usam no layout (menu lateral e rodapé). */
@ControllerAdvice(basePackages = "br.com.brzn.controller.web")
public class GlobalModelAdvice {

	private final NavigationService navigationService;

	public GlobalModelAdvice(NavigationService navigationService) {
		this.navigationService = navigationService;
	}

	@ModelAttribute("menu")
	public NavigationMenu menu() {
		return navigationService.menu();
	}
}
