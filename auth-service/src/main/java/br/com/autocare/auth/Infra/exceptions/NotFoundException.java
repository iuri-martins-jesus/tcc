package br.com.autocare.auth.Infra.exceptions;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
            super(message);
    }
}
