package br.com.autocare.manutencao.Infra.exceptions;

public class ErroDesconhecidoException extends RuntimeException {
    public ErroDesconhecidoException(String message) {
        super(message);
    }
}
