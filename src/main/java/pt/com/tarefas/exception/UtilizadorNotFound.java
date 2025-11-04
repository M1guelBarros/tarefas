package pt.com.tarefas.exception;

import org.springframework.http.HttpStatus;

public class UtilizadorNotFound extends RuntimeException implements APIExceptionContrato {

  private final String code = "UTILIZADOR_NOT_FOUND";
  private String mensagem;

  public UtilizadorNotFound(String message) {
    this.mensagem = message;
  }

  @Override
  public String getCode() {
    return this.code;
  }

  @Override
  public String getMensagem() {
    return this.mensagem;
  }

  @Override
  public HttpStatus getHttpStatus() {
    return HttpStatus.NOT_FOUND;
  }
}
