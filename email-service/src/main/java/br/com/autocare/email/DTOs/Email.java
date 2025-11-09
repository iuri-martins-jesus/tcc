package br.com.autocare.email.DTOs;

public record Email(Long userId,
                    String emailPra,
                    String emailAssunto,
                    String mensagem) {
}
