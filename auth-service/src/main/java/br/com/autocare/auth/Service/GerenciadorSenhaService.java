package br.com.autocare.auth.Service;

import br.com.autocare.auth.Dto.TrocarSenhaRequest;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;

import java.util.Map;
import java.util.UUID;

public interface GerenciadorSenhaService {
    String solicitarTrocaSenha(Map<String, String> email, HttpServletRequest request);
    ResponseEntity<String> trocarSenha(TrocarSenhaRequest trocarSenhaRequest);
}
