package br.com.autocare.auth.VOs.Usuario;

public abstract class Pessoa {
    private String primeiroNome;
    private String sobrenome;
    private String documento;
    private String dataNascimento;

    public Pessoa(String primeiroNome, String sobrenome, String documento, String dataNascimento) {
        this.primeiroNome = primeiroNome;
        this.sobrenome = sobrenome;
        this.documento = documento;
        this.dataNascimento = dataNascimento;
    }

    public Pessoa() {
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public String getPrimeiroNome() {
        return primeiroNome;
    }

    public void setPrimeiroNome(String primeiroNome) {
        this.primeiroNome = primeiroNome;
    }
}
