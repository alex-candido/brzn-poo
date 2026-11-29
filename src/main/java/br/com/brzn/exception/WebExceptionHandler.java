package br.com.brzn.exception;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import br.com.brzn.service.NavigationService;

/** Erros das páginas viram a página de erro em pt-BR (a API tem o ApiExceptionHandler). */
@ControllerAdvice(basePackages = "br.com.brzn.controller.web")
public class WebExceptionHandler {

	private final MessageSource messages;
	private final NavigationService navigationService;

	public WebExceptionHandler(MessageSource messages, NavigationService navigationService) {
		this.messages = messages;
		this.navigationService = navigationService;
	}

	@ExceptionHandler(BusinessException.class)
	ModelAndView handleBusiness(BusinessException ex) {
		String title = ex.getStatus() == HttpStatus.NOT_FOUND ? "Página não encontrada" : "Não foi possível continuar";
		return page(ex.getStatus(), title, messages.getMessage(ex.getCode(), ex.getArgs(), ex.getCode(),
				LocaleContextHolder.getLocale()));
	}

	/** Filtro com valor inválido na URL (ex.: type=CASSINO). */
	@ExceptionHandler(BindException.class)
	ModelAndView handleBind(BindException ex) {
		return page(HttpStatus.BAD_REQUEST, "Filtro inválido", "Algum filtro da busca tem um valor que não existe.");
	}

	private ModelAndView page(HttpStatus status, String title, String message) {
		ModelAndView mav = new ModelAndView("pages/error", status);
		mav.addObject("status", status.value());
		mav.addObject("title", title);
		mav.addObject("message", message);
		mav.addObject("nav", "");
		mav.addObject("menu", navigationService.menu());
		return mav;
	}
}
