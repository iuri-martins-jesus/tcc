package br.com.autocare.email.DTOs;

import java.util.UUID;

public record GerenciadorSenha(UUID id, String dataExpiracao, String emailPra, Long idUser, String link) {
}
