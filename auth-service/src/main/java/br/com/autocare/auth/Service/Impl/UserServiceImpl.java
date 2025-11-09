package br.com.autocare.auth.Service.Impl;

import br.com.autocare.auth.Dto.EmailSend;
import br.com.autocare.auth.Dto.RegisterRequest;
import br.com.autocare.auth.Dto.TrocarSenhaRequest;
import br.com.autocare.auth.Dto.UserResponse;
import br.com.autocare.auth.Dto.Usuario.EnderecoDto;
import br.com.autocare.auth.Dto.Usuario.VerificaMecanicoProprietario;
import br.com.autocare.auth.Enum.Role;
import br.com.autocare.auth.Infra.exceptions.DatabaseException;
import br.com.autocare.auth.Infra.exceptions.SenhaJaUtilizadaException;
import br.com.autocare.auth.Model.Endereco;
import br.com.autocare.auth.Model.User;
import br.com.autocare.auth.Model.Usuario;
import br.com.autocare.auth.Producers.UsuarioProducer;
import br.com.autocare.auth.Repository.EnderecoRepository;
import br.com.autocare.auth.Repository.UserRepository;
import br.com.autocare.auth.Repository.UsuarioRepository;
import br.com.autocare.auth.Service.UserService;
import br.com.autocare.auth.VOs.Usuario.Contato;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.logging.Level;
import java.util.logging.Logger;

@Service("UserService")
public class UserServiceImpl implements UserService {

    private final Logger log = Logger.getLogger(UserServiceImpl.class.getName());
    private final UserRepository userRepository;
    private final UsuarioRepository usuarioRepository;
    private final EnderecoRepository enderecoRepository;
    private final UsuarioProducer usuarioProducer;


    @Override
    public UserResponse createUser(RegisterRequest registerRequest) {
        try {
            Usuario usuario = new Usuario();
            switch (registerRequest.usuario().getTipoUsuario()) {
                case CLIENTE -> {
                    usuario = criarUsuario(registerRequest, Role.CLIENTE);
                }
                case MECANICO -> {
                    usuario = criarUsuario(registerRequest, Role.MECANICO);
                }
            }
            User user = userRepository.save(new User(registerRequest.login(), new BCryptPasswordEncoder().encode(registerRequest.password()), usuario));

            usuarioProducer.filaCriarUserEmail(new EmailSend(usuario.getId(), usuario.getContato().getEmail(), "Criar Usuario", "Cliente criado"));
            log.info("Usuario do id: " + user.getId() + ", criado com sucesso");
            return new UserResponse(user.getUsername(), LocalDateTime.now(), usuario.getTipoUsuario());
        } catch (DataIntegrityViolationException e) {
            log.log(Level.WARNING, e.getMessage());
            throw new DatabaseException("Já existe um usuário com este e-mail.");
        }
    }

    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public void trocarSenha(Long id, TrocarSenhaRequest trocarSenhaRequest) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        User user = userRepository.findById(id)
                .orElseThrow(NullPointerException::new);
        if (encoder.matches(encoder.encode(trocarSenhaRequest.senhaNova()), user.getPassword()))
            throw new SenhaJaUtilizadaException("A nova senha não pode ser igual à senha atual.");

        user.setSenha(encoder.encode(trocarSenhaRequest.senhaNova()));
        userRepository.save(user);
        log.info("Usuario: " + user.getId() + " atualizado com sucesso");
    }

    @Override
    public ResponseEntity<Void> verificar(VerificaMecanicoProprietario verificaMecanicoProprietario) {
        if (userRepository.existsByIdAndUsuario_TipoUsuario(verificaMecanicoProprietario.mecanicoId(), Role.MECANICO) && userRepository.existsByIdAndUsuario_TipoUsuario(verificaMecanicoProprietario.proprietarioId(), Role.CLIENTE))
            return ResponseEntity.ok().build();
        return ResponseEntity.notFound().build();
    }

    @Override
    public User loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmail(username);
    }

    private Usuario criarUsuario(RegisterRequest registerRequest, Role tipoUsuario) {
        try {
            return usuarioRepository.save(new Usuario(registerRequest.usuario().getPrimeiroNome(),
                    registerRequest.usuario().getSobrenome(),
                    registerRequest.usuario().getDocumento(),
                    registerRequest.usuario().getDataNascimento(),
                    tipoUsuario,
                    criarEndereco(registerRequest.usuario().getEndereco()),
                    new Contato(registerRequest.usuario().getContato())
            ));
        } catch (Exception e) {
            log.log(Level.WARNING, e.getMessage());
            throw new RuntimeException(e);
        }
    }

    private Endereco criarEndereco(EnderecoDto endereco) {
        try {
            return enderecoRepository.save(new Endereco(endereco));
        } catch (Exception e) {
            log.log(Level.WARNING, e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public UserServiceImpl(UserRepository userRepository, UsuarioRepository usuarioRepository, EnderecoRepository enderecoRepository, UsuarioProducer usuarioProducer) {
        this.userRepository = userRepository;
        this.usuarioRepository = usuarioRepository;
        this.enderecoRepository = enderecoRepository;
        this.usuarioProducer = usuarioProducer;
    }
}
