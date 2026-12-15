package br.com.pferreira.cliente_service.exception;

/**
 * @author Pedro Ferreira
 */

public class RecursoNaoEncontradoException extends RuntimeException {
  public RecursoNaoEncontradoException(String message) {
    super(message);
  }
}
