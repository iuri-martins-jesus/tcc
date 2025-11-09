package br.com.autocare.auth.Repository;

import br.com.autocare.auth.Model.GerenciadorSenha;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface GerenciadorSenhaRep extends JpaRepository<GerenciadorSenha, UUID> {
}
