package pt.com.tarefas.handler;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import pt.com.tarefas.dto.ErrorResponse;
import pt.com.tarefas.dto.ValidateError;
import pt.com.tarefas.exception.APIExceptionContrato;

import java.net.http.HttpResponse;
import java.util.List;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleAPIException(APIExceptionContrato contrato) {
        HttpStatus status = contrato.getHttpStatus();

        ErrorResponse erro = new ErrorResponse(
                contrato.getCode(),
                contrato.getMensagem(),
                status.value()
        );

        return ResponseEntity.status(status).body(erro);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException validException) {
        List<ValidateError> errors = validException.getBindingResult().getFieldErrors().stream()
                .map(fieldError -> new ValidateError (fieldError.getField(), fieldError.getDefaultMessage()))
                .toList();
        ErrorResponse errorResponse = new ErrorResponse(
                "FIELD_VALIDATE_ERROR",
                "CAMPOS PREENCHIDOS INCORRETAMENTE",
                HttpStatus.BAD_REQUEST.value(),
                errors
        );
        return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        log.error("OCORREU UM ERRO INTERNO: " + ex.getMessage());
        log.error("OCORREU UM ERRO INTERNO CAUSA: " + ex.getCause());
        ErrorResponse erro = new ErrorResponse("INTERNAL_SERVER_ERROR",
                "Ocorreu um erro inesperado",
                HttpStatus.INTERNAL_SERVER_ERROR.value()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erro);
    }
}
