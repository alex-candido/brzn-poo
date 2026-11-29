package br.com.brzn.exception;

import org.springframework.http.HttpStatus;

/**
 * Regra de negócio violada. Carrega uma chave de mensagem (messages.properties), que o
 * ApiExceptionHandler traduz para o idioma da requisição e devolve também no campo "code".
 */
public class BusinessException extends RuntimeException {

	private final HttpStatus status;
	private final String code;
	private final transient Object[] args;

	/** Regra violada (422). */
	public BusinessException(String code, Object... args) {
		this(HttpStatus.UNPROCESSABLE_CONTENT, code, args);
	}

	public BusinessException(HttpStatus status, String code, Object... args) {
		super(code);
		this.status = status;
		this.code = code;
		this.args = args;
	}

	/** Conflito com um dado que já existe (409). */
	public static BusinessException conflict(String code, Object... args) {
		return new BusinessException(HttpStatus.CONFLICT, code, args);
	}

	public HttpStatus getStatus() { return status; }
	public String getCode() { return code; }
	public Object[] getArgs() { return args; }
}
