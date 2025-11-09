package br.com.autocare.auth.Controller;

import br.com.autocare.auth.Dto.TrocarSenhaRequest;
import br.com.autocare.auth.Service.GerenciadorSenhaService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping
public class UserConfigController extends BaseController{

    private final GerenciadorSenhaService gerenciadorSenhaService;

    @PostMapping("solicitartrocasenha")
    public ResponseEntity<String> trocarSenha(@RequestBody Map<String, String> email, HttpServletRequest request) {
        return ResponseEntity.ok().body(gerenciadorSenhaService.solicitarTrocaSenha(email, request));
    }

    @PatchMapping("trocarsenha")
    public ResponseEntity<String> trocarSenha(@RequestBody TrocarSenhaRequest trocarSenhaRequest) {
        return gerenciadorSenhaService.trocarSenha(trocarSenhaRequest);
    }

    public UserConfigController(GerenciadorSenhaService gerenciadorSenhaService) {
        this.gerenciadorSenhaService = gerenciadorSenhaService;
    }
}
