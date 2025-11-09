package br.com.autocare.manutencao.Dto;

import br.com.autocare.manutencao.Enum.StatusServico;
import br.com.autocare.manutencao.Enum.TipoServico;
import br.com.autocare.manutencao.Model.Servico;
import br.com.autocare.manutencao.Model.Veiculo;
import jakarta.persistence.*;

public class ServicoResponse {
    private Long id;
    private TipoServico tipoServico;
    private String descricao;
    private Long idVeiculo;
    private StatusServico status;
    private Long idMecanico;
    private Long idProprietario;

    public ServicoResponse() {
    }

    public ServicoResponse(Servico servico) {
        this.id = servico.getId();
        this.tipoServico = servico.getTipoServico();
        this.descricao = servico.getDescricao();
        this.idVeiculo = servico.getVeiculo().getId();
        this.status = servico.getStatus();
        this.idMecanico = servico.getIdMecanico();
        this.idProprietario = servico.getIdProprietario();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoServico getTipoServico() {
        return tipoServico;
    }

    public void setTipoServico(TipoServico tipoServico) {
        this.tipoServico = tipoServico;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Long getIdVeiculo() {
        return idVeiculo;
    }

    public void setIdVeiculo(Long idVeiculo) {
        this.idVeiculo = idVeiculo;
    }

    public Long getIdMecanico() {
        return idMecanico;
    }

    public void setIdMecanico(Long idMecanico) {
        this.idMecanico = idMecanico;
    }

    public Long getIdProprietario() {
        return idProprietario;
    }

    public void setIdProprietario(Long idProprietario) {
        this.idProprietario = idProprietario;
    }

    public StatusServico getStatus() {
        return status;
    }

    public void setStatus(StatusServico status) {
        this.status = status;
    }
}
