package br.com.autocare.auth.Dto;


import br.com.autocare.auth.Dto.Usuario.UsuarioDto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegisterRequest(@NotBlank @Email String login, @NotBlank String password, @NotNull UsuarioDto usuario) {
}
