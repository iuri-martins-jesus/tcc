package br.com.autocare.auth.Dto.Usuario;


import jakarta.validation.constraints.Email;

public class ContatoDto {
    @Email(message = "Email contado está invalidado")
    private String email;
    private String ddd;
    private String telefone;

    public ContatoDto() {
    }

    public ContatoDto(String email, String ddd, String telefone) {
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
