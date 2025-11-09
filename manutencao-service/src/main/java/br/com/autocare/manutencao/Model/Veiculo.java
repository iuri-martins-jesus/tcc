package br.com.autocare.manutencao.Model;

import br.com.autocare.manutencao.Dto.VeiculoRequest;
import br.com.autocare.manutencao.Enum.TipoCombustivel;
import br.com.autocare.manutencao.Enum.TipoVeiculo;
import jakarta.persistence.*;

@Entity
public class Veiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    private String placa;
    private String marca;
    private String modelo;
    private String cor;
    @Enumerated(EnumType.STRING)
    private TipoVeiculo tipoVeiculo;
    private int anoFabricacao;
    @Enumerated(EnumType.STRING)
    private TipoCombustivel tipoCombustivel;
    private int anoModelo;
    @Column(nullable = false)
    private Long idProprietario;

    public Veiculo() {
    }

    public Veiculo(VeiculoRequest veiculoDto) {
        this.placa = veiculoDto.placa();
        this.marca = veiculoDto.marca();
        this.modelo = veiculoDto.modelo();
        this.cor = veiculoDto.cor();
        this.tipoVeiculo = veiculoDto.tipoVeiculo();
        this.anoFabricacao = veiculoDto.anoFabricacao();
        this.tipoCombustivel = veiculoDto.tipoCombustivel();
        this.anoModelo = veiculoDto.anoModelo();
        this.idProprietario = veiculoDto.idProprietario();
    }

    public Long getId() {
        return id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public TipoVeiculo getTipoVeiculo() {
        return tipoVeiculo;
    }

    public void setTipoVeiculo(TipoVeiculo tipoVeiculo) {
        this.tipoVeiculo = tipoVeiculo;
    }

    public void setAnoFabricacao(int anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    public void setAnoModelo(int anoModelo) {
        this.anoModelo = anoModelo;
    }

    public int getAnoFabricacao() {
        return anoFabricacao;
    }

    public int getAnoModelo() {
        return anoModelo;
    }

    public TipoCombustivel getTipoCombustivel() {
        return tipoCombustivel;
    }

    public void setTipoCombustivel(TipoCombustivel tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
    }

    public Long getIdProprietario() {
        return idProprietario;
    }

    public void setIdProprietario(Long idProprietario) {
        this.idProprietario = idProprietario;
    }
}
