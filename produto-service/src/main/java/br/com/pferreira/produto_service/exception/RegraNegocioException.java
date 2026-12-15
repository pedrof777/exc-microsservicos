package br.com.pferreira.produto_service.exception;

/**
 * @author Pedro Ferreira
 */

public class RegraNegocioException extends RuntimeException {
  public RegraNegocioException(String message) {
    super(message);
  }
}
