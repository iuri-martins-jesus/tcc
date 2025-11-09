package br.com.autocare.auth.VOs.Usuario;

import br.com.autocare.auth.Dto.Usuario.ContatoDto;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class Contato {
    @Column(name = "contato_email")
    private String email;
    private String ddd;
    private String telefone;

    public Contato() {
    }

    public Contato(ContatoDto contatoDto) {
        this.email = contatoDto.getEmail();
        this.ddd = contatoDto.getDdd();
        this.telefone = contatoDto.getTelefone();
    }

    public Contato(String email, String ddd, String telefone, String telefone2) {
        this.email = email;
        this.ddd = ddd;
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDdd() {
        return ddd;
    }

    public void setDdd(String ddd) {
        this.ddd = ddd;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
}
