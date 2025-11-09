package br.com.autocare.auth.Dto.Usuario;

import br.com.autocare.auth.Enum.Role;


public class UsuarioDto extends PessoaDto {
    private Role tipoUsuario;
    private ContatoDto contato;
    private EnderecoDto endereco;

    public UsuarioDto(String primeiroNome, String sobrenome, String documento, String dataNascimento, Role tipoUsuario, ContatoDto contato, EnderecoDto endereco) {
        super(primeiroNome, sobrenome, documento, dataNascimento);
        this.tipoUsuario = tipoUsuario;
        this.contato = contato;
        this.endereco = endereco;
    }

    public Role getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(Role tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public ContatoDto getContato() {
        return contato;
    }

    public void setContato(ContatoDto contatoDto) {
        this.contato = contatoDto;
    }

    public EnderecoDto getEndereco() {
        return endereco;
    }

    public void setEndereco(EnderecoDto enderecoDto) {
        this.endereco = enderecoDto;
    }
}
