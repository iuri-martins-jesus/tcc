package br.com.autocare.auth.Dto;

import br.com.autocare.auth.Enum.Role;

import java.time.LocalDateTime;


public record UserResponse (String email, LocalDateTime createdAt, Role role) {
}
