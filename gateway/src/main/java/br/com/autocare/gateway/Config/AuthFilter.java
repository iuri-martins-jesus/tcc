package br.com.autocare.gateway.Config;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;

@Component
public class AuthFilter extends AbstractGatewayFilterFactory<AuthFilter.Config> {

    private static final String HEADER_NAME = "Authorization";
    private final ValidarRotas rotas;

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            ServerHttpRequest request = exchange.getRequest();
            if (rotas.isSecured.test(request)) {
                if (!request.getHeaders().containsKey(HEADER_NAME))
                    throw new RuntimeException("Authorization não existente");
            }
            return chain.filter(exchange.mutate().request(request).build());
        };
    }

    public AuthFilter(ValidarRotas rotas) {
        super(Config.class);
        this.rotas = rotas;
    }

    public static class Config {}
}
