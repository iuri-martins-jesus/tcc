package br.com.autocare.auth.Config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Value("${rabbit.queueEmail.criar}")
    private String criarUser;

    @Value("${rabbit.exchange.criar}")
    public String exchangeCriar;

    @Value("${rabbit.routing.criar}")
    public String criarUserRoutingKey;

    @Bean
    public Queue criarUserQueue() {
        return new Queue(criarUser, true);
    }

    @Bean
    public DirectExchange authExchangeCriar() {
        return new DirectExchange(exchangeCriar);
    }

    @Bean
    public Binding criarUserBinding(Queue criarUserQueue, DirectExchange authExchangeCriar) {
        return BindingBuilder.bind(criarUserQueue).to(authExchangeCriar).with(criarUserRoutingKey);
    }

    @Value("${rabbit.queueEmail.reset}")
    private String resetSenhaUser;

    @Value("${rabbit.exchange.reset}")
    public String exchangeResetSenha;

    @Value("${rabbit.routing.reset}")
    public String resetSenhaRoutingKey;

    @Bean
    public Queue resetSenhaQueue() {
        return new Queue(resetSenhaUser, true);
    }

    @Bean
    public DirectExchange authExchangeReset() {
        return new DirectExchange(exchangeResetSenha);
    }

    @Bean
    public Binding resetSenhaBinding(Queue resetSenhaQueue, DirectExchange authExchangeReset) {
        return BindingBuilder.bind(resetSenhaQueue).to(authExchangeReset).with(resetSenhaRoutingKey);
    }

    @Value("${rabbit.queueEmail.emailGenerico}")
    private String emailGenerico;

    @Value("${rabbit.exchange.emailGenerico}")
    public String exchangeEmailGenerico;

    @Value("${rabbit.routing.emailGenerico}")
    public String emailGenericoRoutingKey;

    @Bean
    public Queue emailGenericoQueue() {
        return new Queue(emailGenerico, true);
    }

    @Bean
    public DirectExchange authExchangeEmailGenerico() {
        return new DirectExchange(exchangeEmailGenerico);
    }

    @Bean
    public Binding emailGenericoBinding(Queue emailGenericoQueue, DirectExchange authExchangeEmailGenerico) {
        return BindingBuilder.bind(emailGenericoQueue).to(authExchangeEmailGenerico).with(emailGenericoRoutingKey);
    }
}
