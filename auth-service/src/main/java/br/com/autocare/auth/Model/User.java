package br.com.autocare.auth.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "auth_user")
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(unique = true, nullable = false)
    @Email
    private String email;
    private String senha;
    private boolean enabled = false;
    @OneToOne
    private Usuario usuario;
    private LocalDateTime createdAt = LocalDateTime.now();

    public User(String email, String senha, Usuario usuario) {
        this.email = email;
        this.senha = senha;
        this.usuario = usuario;
        createdAt = LocalDateTime.now(ZoneId.of("America/Sao_Paulo"));
    }

    public User() {
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return switch (usuario.getTipoUsuario()) {
            case ADMIN -> List.of(new SimpleGrantedAuthority("ROLE_CLIENTE"), new SimpleGrantedAuthority("ROLE_MECANICO"), new SimpleGrantedAuthority("ROLE_ADMIN"));
            case MECANICO -> List.of(new SimpleGrantedAuthority("ROLE_MECANICO"));
            case CLIENTE -> List.of(new SimpleGrantedAuthority("ROLE_CLIENTE"));
        };
    }

    public Long getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    @Override
    public String getPassword() {
        return senha;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    @Override
    public String getUsername() {
        return email;
    }
}
