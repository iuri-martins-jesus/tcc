package br.com.autocare.manutencao.Config;

import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
import java.util.List;

@Configuration
public class RestTemplateConfig {

    private final JwtRequestInterceptor jwtRequestInterceptor;

    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        RestTemplate restTemplate = builder.build();
        restTemplate.setInterceptors(List.of(jwtRequestInterceptor));
        return restTemplate;
    }

    public RestTemplateConfig(JwtRequestInterceptor jwtRequestInterceptor) {
        this.jwtRequestInterceptor = jwtRequestInterceptor;
    }
}

