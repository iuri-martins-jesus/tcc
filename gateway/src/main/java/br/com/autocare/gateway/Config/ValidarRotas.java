package br.com.autocare.gateway.Config;

import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.function.Predicate;

@Component
public class ValidarRotas {

    private static final List<String> ROTAS = List.of("auth-service/login", "auth-service/cadastro", "auth-service/solicitartrocasenha", "auth-service/trocarsenha");

    Predicate<ServerHttpRequest> isSecured = request ->
            ROTAS.stream().noneMatch(rota ->
                    request.getURI().getPath().contains(rota));
}
