package br.com.autocare.auth.Infra.exceptions;

import org.springframework.http.HttpStatus;

import java.time.Instant;

public record ResponseError(HttpStatus status, String message, Instant timestamp, String path) {
}
