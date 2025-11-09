package br.com.autocare.manutencao.Infra;

import br.com.autocare.manutencao.Infra.exceptions.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

@ControllerAdvice
public class InterceptorErros {

    @ExceptionHandler(TokenException.class)
    public ResponseEntity<ResponseError> handleException(TokenException e, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(
                new ResponseError(HttpStatus.FORBIDDEN,
                        e.getMessage(),
                        Instant.now(),
                        request.getRequestURI()
                ));
    }

    @ExceptionHandler(DatabaseException.class)
    public ResponseEntity<ResponseError> handleException(DatabaseException e, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                new ResponseError(HttpStatus.CONFLICT,
                        e.getMessage(),
                        Instant.now(),
                        request.getRequestURI()
                ));
    }

    @ExceptionHandler(ErroDesconhecidoException.class)
    public ResponseEntity<ResponseError> handleException(ErroDesconhecidoException e, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                new ResponseError(HttpStatus.INTERNAL_SERVER_ERROR,
                        e.getMessage(),
                        Instant.now(),
                        request.getRequestURI()
                ));
    }

    @ExceptionHandler(AnoFabException.class)
    public ResponseEntity<ResponseError> handleException(AnoFabException e, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new ResponseError(HttpStatus.BAD_REQUEST,
                        e.getMessage(),
                        Instant.now(),
                        request.getRequestURI()
                ));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseError> handleException(MethodArgumentNotValidException e, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new ResponseError(HttpStatus.BAD_REQUEST,
                        e.getMessage(),
                        Instant.now(),
                        request.getRequestURI()
                ));
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ResponseError> handleException(NotFoundException e, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ResponseError(HttpStatus.NOT_FOUND,
                        e.getMessage(),
                        Instant.now(),
                        request.getRequestURI()
                ));
    }
}
