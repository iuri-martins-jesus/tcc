package br.com.autocare.manutencao;

import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableRabbit
public class ManutencaoApplication {
    public static void main(String[] args) {
        SpringApplication.run(ManutencaoApplication.class, args);
    }
}
