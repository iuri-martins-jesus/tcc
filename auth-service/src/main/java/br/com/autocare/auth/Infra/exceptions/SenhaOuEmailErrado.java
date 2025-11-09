package br.com.autocare.auth.Infra.exceptions;

public class SenhaOuEmailErrado extends RuntimeException {
    public SenhaOuEmailErrado(String message) {
            super(message);
    }
}
