package br.com.autocare.auth.Dto;


public record EmailSend(Long userId,
                        String emailPra,
                        String emailAssunto,
                        String mensagem) {
}
