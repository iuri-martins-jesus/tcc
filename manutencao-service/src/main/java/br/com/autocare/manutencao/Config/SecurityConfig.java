package br.com.autocare.manutencao.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final SecurityFilter securityFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(sessionManagement -> sessionManagement.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.GET, "/veiculo/**").hasRole("CLIENTE")
                        .requestMatchers(HttpMethod.POST, "/veiculo").hasRole("CLIENTE")
                        .requestMatchers(HttpMethod.POST, "/servico").hasRole("CLIENTE")
                        .requestMatchers(HttpMethod.GET, "/servico/findall").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/servico/cliente/**").hasRole("CLIENTE")
                        .requestMatchers(HttpMethod.GET, "/servico/mecanico/**").hasRole("MECANICO")
                        .requestMatchers(HttpMethod.GET, "/servico/mecanico/servicos/**").hasRole("MECANICO")
                        .requestMatchers(HttpMethod.PATCH, "/servico/mecanico/**").hasRole("MECANICO")
                        .anyRequest().authenticated()
                ).cors(AbstractHttpConfigurer::disable)
                .addFilterBefore(securityFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    public SecurityConfig(SecurityFilter securityFilter) {
        this.securityFilter = securityFilter;
    }
}
