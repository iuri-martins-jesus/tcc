package br.com.autocare.auth.Model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class GerenciadorSenha {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    private LocalDateTime dataExpiracao;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public GerenciadorSenha(LocalDateTime dataExpiracao, User user) {
        this.dataExpiracao = dataExpiracao;
        this.user = user;
    }

    public GerenciadorSenha() {

    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getDataExpiracao() {
        return dataExpiracao;
    }

    public void setDataExpiracao(LocalDateTime dataExpiracao) {
        this.dataExpiracao = dataExpiracao;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
