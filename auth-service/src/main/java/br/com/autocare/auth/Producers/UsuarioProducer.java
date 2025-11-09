package br.com.autocare.auth.Producers;

import br.com.autocare.auth.Dto.EmailSend;
import com.google.gson.Gson;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class UsuarioProducer {

    private final RabbitTemplate rabbitTemplate;

    public void filaCriarUserEmail(EmailSend emailSend) {
        rabbitTemplate.convertAndSend("auth.exchange.criar", "routing.criar.user", new Gson().toJson(emailSend));
    }

    public UsuarioProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }
}
