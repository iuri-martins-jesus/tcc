package br.com.autocare.auth.Service.Impl;

import br.com.autocare.auth.Dto.EmailSend;
import br.com.autocare.auth.Dto.GerenciadorSenhaSerial;
import br.com.autocare.auth.Dto.TrocarSenhaRequest;
import br.com.autocare.auth.Infra.exceptions.NotFoundException;
import br.com.autocare.auth.Model.GerenciadorSenha;
import br.com.autocare.auth.Model.User;
import br.com.autocare.auth.Producers.GerenciadorSenhaProducer;
import br.com.autocare.auth.Repository.GerenciadorSenhaRep;
import br.com.autocare.auth.Service.GerenciadorSenhaService;
import br.com.autocare.auth.Service.UserService;
import br.com.autocare.auth.utils.FuncoesUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeoutException;

@Service
public class GerenciadoSenhaServiceImpl implements GerenciadorSenhaService {

    private final GerenciadorSenhaRep gerenciadorSenhaRep;
    private final UserService userService;
    private final GerenciadorSenhaProducer gerenciadorSenhaProducer;
    private final Logger logger = LoggerFactory.getLogger(getClass());

    public String solicitarTrocaSenha(Map<String, String> email, HttpServletRequest request) {
        try {
            User user = userService.getUserByEmail(email.get("login"));
            System.out.println(request.getRequestURL().toString());
            GerenciadorSenha gerenciadorSenha = criarGerenciadorSenha(user);
            gerenciadorSenhaProducer.filaEnviarEmailResetSenha(new GerenciadorSenhaSerial(gerenciadorSenha.getId(),
                    gerenciadorSenha.getDataExpiracao().toString(), email.get("login") ,
                    user.getId(), request.getRequestURL().toString()));
            return "Um link para troca da senha foi enviado em seu login";
        } catch (NullPointerException e) {
            logger.error(e.getMessage());
            throw new NotFoundException("Não usuario criado com este login");
        } catch (Exception e) {
            logger.error(e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public ResponseEntity<String> trocarSenha(TrocarSenhaRequest trocarSenhaRequest) {
        try {
            if (!trocarSenhaRequest.senhaNova().equals(trocarSenhaRequest.senhaConfirmada()))
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("As senhas tem que ser Idênticas.");
            GerenciadorSenha gerenciadorSenha = getGerenciadorSenhaById(trocarSenhaRequest.idGerenciador());
            userService.trocarSenha(gerenciadorSenha.getUser().getId(), trocarSenhaRequest);
            gerenciadorSenhaProducer.filaEnviarEmail(new EmailSend(gerenciadorSenha.getUser().getId(),
                    gerenciadorSenha.getUser().getUsername(),
                    "Senha alterada",
                    "Sua senha foi alterada com sucesso"
                    ));
            return ResponseEntity.status(HttpStatus.OK).body("Senha trocada com sucesso");
        } catch (NullPointerException e) {
            logger.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Não encontrado, solicite novamente troca de senha.");
        } catch (TimeoutException e) {
            logger.error(e.getMessage());
            gerenciadorSenhaRep.deleteById(trocarSenhaRequest.idGerenciador());
            return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body("Tempo esgotado, solicite novamente troca de senha.");
        } catch (Exception e) {
            logger.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erro desconhecido");
        }
    }

    private GerenciadorSenha getGerenciadorSenhaById(UUID id) throws TimeoutException {
        GerenciadorSenha gerenciadorSenha = gerenciadorSenhaRep.getReferenceById(id);
        if (LocalDateTime.now().isAfter(gerenciadorSenha.getDataExpiracao()))
            throw new TimeoutException("Tempo esgotado, solicite novamente troca de senha");
        return gerenciadorSenha;
    }

    private GerenciadorSenha criarGerenciadorSenha(User user) {
        try {
            GerenciadorSenha gerenciadorSenha = new GerenciadorSenha(FuncoesUtil.meiaHoraDepois(), user);
            return gerenciadorSenhaRep.save(gerenciadorSenha);
        } catch (Exception e) {
            logger.error(e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public GerenciadoSenhaServiceImpl(GerenciadorSenhaRep gerenciadorSenhaRep, UserService userService, GerenciadorSenhaProducer gerenciadorSenhaProducer) {
        this.gerenciadorSenhaRep = gerenciadorSenhaRep;
        this.userService = userService;
        this.gerenciadorSenhaProducer = gerenciadorSenhaProducer;
    }
}
