package br.com.autocare.manutencao.Infra.exceptions;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
            super(message);
    }
}
