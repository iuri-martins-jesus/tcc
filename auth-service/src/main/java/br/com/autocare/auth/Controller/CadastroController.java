package br.com.autocare.auth.Controller;

import br.com.autocare.auth.Dto.RegisterRequest;
import br.com.autocare.auth.Dto.TrocarSenhaRequest;
import br.com.autocare.auth.Dto.UserResponse;
import br.com.autocare.auth.Dto.Usuario.VerificaMecanicoProprietario;
import br.com.autocare.auth.Service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("cadastro")
public class CadastroController extends BaseController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserResponse> registerUser(@RequestBody RegisterRequest registerRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(registerRequest));
    }

    @PostMapping("verificaids")
    public ResponseEntity<Void> verificaMencanicoEProprietario(@RequestBody VerificaMecanicoProprietario verificaMecanicoProprietario) {
        return userService.verificar(verificaMecanicoProprietario);
    }

    public CadastroController(UserService userService) {
        this.userService = userService;
    }
}
