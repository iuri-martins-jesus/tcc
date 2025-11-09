package br.com.autocare.auth.Model;

import br.com.autocare.auth.Enum.Role;
import br.com.autocare.auth.VOs.Usuario.Contato;
import br.com.autocare.auth.VOs.Usuario.Pessoa;
import jakarta.persistence.*;

@Entity
@Table(name = "auth_usuario")
public class Usuario extends Pessoa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private Role tipoUsuario;
    @OneToOne
    private Endereco endereco;
    @Embedded
    private Contato contato;

    public Usuario(String primeiroNome, String sobrenome, String documento, String dataNascimento, Role tipoUsuario, Endereco endereco, Contato contato) {
        super(primeiroNome, sobrenome, documento, dataNascimento);
        this.tipoUsuario = tipoUsuario;
        this.endereco = endereco;
        this.contato = contato;
    }

    public Usuario() {
        super();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Role getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(Role tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public Contato getContato() {
        return contato;
    }

    public void setContato(Contato contato) {
        this.contato = contato;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
}
