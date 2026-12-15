package br.com.pferreira.cliente_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Pedro Ferreira
 */

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(RecursoNaoEncontradoException.class)
  public ProblemDetail handleNotFound(RecursoNaoEncontradoException ex){
    ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    problem.setTitle("Recurso não encotrado");
    return problem;
  }

  @ExceptionHandler(RegraNegocioException.class)
  public ProblemDetail handleBussinesRoule(RegraNegocioException ex){
    ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
    problem.setTitle("Conflito de regra de negócio");
    return problem;
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ProblemDetail handleValidation(MethodArgumentNotValidException ex){
    ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Dados inválidos na requisição");
    problem.setTitle("Erro de validação");

    Map<String, String> erros =  new HashMap<>();
    ex.getBindingResult()
            .getFieldErrors()
            .forEach( err -> erros.put(err.getField(), err.getDefaultMessage()));
    problem.setProperty("campos", erros);
    return problem;
  }
}
