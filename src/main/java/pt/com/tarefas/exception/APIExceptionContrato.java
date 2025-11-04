package pt.com.tarefas.exception;

import org.springframework.http.HttpStatus;

public interface APIExceptionContrato {
    String getCode();
    String getMensagem();
    HttpStatus getHttpStatus();

}
