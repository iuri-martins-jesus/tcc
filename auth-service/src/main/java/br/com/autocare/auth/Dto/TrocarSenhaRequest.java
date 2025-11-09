package br.com.autocare.auth.Dto;

import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public record TrocarSenhaRequest(@NotBlank UUID idGerenciador, @NotBlank String senhaNova, @NotBlank String senhaConfirmada) {
}
