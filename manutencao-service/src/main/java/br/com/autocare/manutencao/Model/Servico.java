package br.com.autocare.manutencao.Model;

import br.com.autocare.manutencao.Dto.ServicoRequest;
import br.com.autocare.manutencao.Enum.StatusServico;
import br.com.autocare.manutencao.Enum.TipoServico;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.ZoneId;

@Entity
public class Servico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private TipoServico tipoServico;
    private String descricao;
    @ManyToOne(fetch = FetchType.LAZY)
    private Veiculo veiculo;
    private Long idMecanico;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private StatusServico status;
    private Long idProprietario;
    @Column(nullable = false, updatable = false)
    private LocalDateTime dataRegistro;
    private LocalDateTime dataFinal;

    public Servico() {
    }

    public Servico(ServicoRequest request) {
        this.descricao = request.descricao();
        this.tipoServico = request.tipoServico();
        this.idMecanico = request.idMecanico();
        this.status = StatusServico.EM_AGUARDO;
        this.idProprietario = request.idProprietario();
        this.dataRegistro = LocalDateTime.now(ZoneId.of("America/Sao_Paulo"));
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

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }

    public Long getIdMecanico() {
        return idMecanico;
    }

    public void setIdMecanico(Long idMecanico) {
        this.idMecanico = idMecanico;
    }

    public StatusServico getStatus() {
        return status;
    }

    public void setStatus(StatusServico status) {
        this.status = status;
    }

    public Long getIdProprietario() {
        return idProprietario;
    }

    public void setIdProprietario(Long idProprietario) {
        this.idProprietario = idProprietario;
    }

    public LocalDateTime getDataRegistro() {
        return dataRegistro;
    }

    public void setDataRegistro(LocalDateTime dataRegistro) {
        this.dataRegistro = dataRegistro;
    }

    public LocalDateTime getDataFinal() {
        return dataFinal;
    }

    public void setDataFinal(LocalDateTime dataFinal) {
        this.dataFinal = dataFinal;
    }
}
