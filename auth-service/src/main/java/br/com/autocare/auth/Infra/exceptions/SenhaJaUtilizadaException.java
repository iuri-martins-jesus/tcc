package br.com.autocare.auth.Infra.exceptions;

public class SenhaJaUtilizadaException extends RuntimeException{
    public SenhaJaUtilizadaException(String message) {
        super(message);
    }
}
