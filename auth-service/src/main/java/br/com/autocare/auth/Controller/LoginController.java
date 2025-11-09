package br.com.autocare.auth.Controller;

import br.com.autocare.auth.Config.ServiceToken;
import br.com.autocare.auth.Dto.LoginRequest;
import br.com.autocare.auth.Infra.exceptions.SenhaOuEmailErrado;
import br.com.autocare.auth.Model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("login")
public class LoginController {

    private final ServiceToken serviceToken;
    private final AuthenticationManager authenticationManager;

    @PostMapping
    public ResponseEntity<String> authenticateUser(@RequestBody LoginRequest loginRequest) {
        try {
            var userPassword = new UsernamePasswordAuthenticationToken(loginRequest.login(), loginRequest.password());
            Authentication authentication = authenticationManager.authenticate(userPassword);

            String token = serviceToken.generateToken((User) authentication.getPrincipal());
            return ResponseEntity.ok().body(token);
        } catch (Exception e) {
            e.printStackTrace();
            throw new SenhaOuEmailErrado("Senha ou email invalido");
        }

    }

    public LoginController(ServiceToken serviceToken, AuthenticationManager authenticationManager) {
        this.serviceToken = serviceToken;
        this.authenticationManager = authenticationManager;
    }
}
