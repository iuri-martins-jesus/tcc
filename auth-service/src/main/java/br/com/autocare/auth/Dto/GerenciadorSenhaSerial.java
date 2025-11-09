package br.com.autocare.auth.Dto;

import java.util.UUID;

public record GerenciadorSenhaSerial(UUID id, String dataExpiracao, String emailPra, Long idUser, String link) {
}
