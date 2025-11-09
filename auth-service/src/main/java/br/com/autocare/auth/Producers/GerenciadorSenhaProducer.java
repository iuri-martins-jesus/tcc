package br.com.autocare.auth.Producers;

import br.com.autocare.auth.Dto.EmailSend;
import br.com.autocare.auth.Dto.GerenciadorSenhaSerial;
import com.google.gson.Gson;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class GerenciadorSenhaProducer {

    private final RabbitTemplate rabbitTemplate;

    public void filaEnviarEmail(EmailSend emailSend) {
        rabbitTemplate.convertAndSend("auth.exchange.email", "routing.login.enviar", new Gson().toJson(emailSend));
    }

    public void filaEnviarEmailResetSenha(GerenciadorSenhaSerial emailSend) {
        rabbitTemplate.convertAndSend("auth.exchange.reset", "routing.reset.senha", new Gson().toJson(emailSend));
    }

    public GerenciadorSenhaProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }
}
