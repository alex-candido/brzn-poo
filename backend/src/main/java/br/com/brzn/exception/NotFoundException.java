package br.com.brzn.exception;

import org.springframework.http.HttpStatus;

/** Recurso não encontrado (404). */
public class NotFoundException extends BusinessException {

	public NotFoundException(String code, Object... args) {
		super(HttpStatus.NOT_FOUND, code, args);
	}
}
