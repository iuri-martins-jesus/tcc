package br.com.autocare.manutencao.Infra.exceptions;

public class DatabaseException extends RuntimeException {
    public DatabaseException(String message) {
            super(message);
    }
}
