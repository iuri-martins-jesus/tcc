package br.com.autocare.email.Consumer;

import br.com.autocare.email.DTOs.Email;
import br.com.autocare.email.DTOs.GerenciadorSenha;
import br.com.autocare.email.Service.EmailService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class EmailConsumer {

    private final EmailService emailService;

    @RabbitListener(queues = "auth.criar.user")
    public void sendEmailCriarUser(@Payload String payload) throws JsonProcessingException {
        Email email = new ObjectMapper().readValue(payload, Email.class);
        emailService.enviarEmail(email);
    }

    @RabbitListener(queues = "auth.reset.senha")
    public void sendEmailResetSenha(@Payload String payload) {
        GerenciadorSenha email = new Gson().fromJson(payload, GerenciadorSenha.class);
        String emailMensagem = email.link()+"/"+email.id().toString();
        emailService.enviarEmail(new Email(email.idUser(), email.emailPra(), "Solicitação troca de senha", emailMensagem));
    }

//    @RabbitListener(queues = "email.enviar")
//    public void sendEmailGenerico(@Payload String payload) {
//        Email email = new Gson().fromJson(payload, Email.class);
//        emailService.enviarEmail(email);
//    }

    public EmailConsumer(EmailService emailService) {
        this.emailService = emailService;
    }
}
