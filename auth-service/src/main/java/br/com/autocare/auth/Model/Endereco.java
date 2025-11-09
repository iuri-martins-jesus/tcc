package br.com.autocare.auth.Model;

import br.com.autocare.auth.Dto.Usuario.EnderecoDto;
import jakarta.persistence.*;

@Entity
@Table(name = "auth_endereco")
public class Endereco {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(length = 50, name = "endereco_rua")
    private String rua;
    @Column(length = 30, name = "endereco_bairro")
    private String bairro;
    @Column(length = 10, name = "endereco_numero")
    private String numero;
    @Column(length = 90, name = "endereco_complemento")
    private String complemento;
    @Column(length = 9, name = "endereco_cep")
    private String cep;
    @Column(length = 50, name = "endereco_cidade")
    private String cidade;
    @Column(length = 2, name = "endereco_uf")
    private String uf;

    public Endereco() {
    }

    public Endereco(EnderecoDto enderecoDto) {
        this.rua = enderecoDto.getRua();
        this.bairro = enderecoDto.getBairro();
        this.numero = enderecoDto.getNumero();
        this.complemento = enderecoDto.getComplemento();
        this.cep = enderecoDto.getCep();
        this.cidade = enderecoDto.getCidade();
        this.uf = enderecoDto.getUf();
    }

    public Endereco(String rua, String bairro, String numero, String complemento, String cep, String cidade, String uf) {
        this.rua = rua;
        this.bairro = bairro;
        this.numero = numero;
        this.complemento = complemento;
        this.cep = cep;
        this.cidade = cidade;
        this.uf = uf;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }
}
