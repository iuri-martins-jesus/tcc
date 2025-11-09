package br.com.autocare.auth.Service;

import br.com.autocare.auth.Dto.RegisterRequest;
import br.com.autocare.auth.Dto.TrocarSenhaRequest;
import br.com.autocare.auth.Dto.UserResponse;
import br.com.autocare.auth.Dto.Usuario.VerificaMecanicoProprietario;
import br.com.autocare.auth.Model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.UUID;

public interface UserService extends UserDetailsService {
    UserResponse createUser(RegisterRequest registerRequest);
    User getUserByEmail(String email);
    void trocarSenha(Long id, TrocarSenhaRequest trocarSenhaRequest);

    ResponseEntity<Void> verificar(VerificaMecanicoProprietario verificaMecanicoProprietario);
}
