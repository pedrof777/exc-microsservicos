package br.com.pferreira.cliente_service.exception;

/**
 * @author Pedro Ferreira
 */

public class RegraNegocioException extends RuntimeException {
  public RegraNegocioException(String message) {
    super(message);
  }
}
