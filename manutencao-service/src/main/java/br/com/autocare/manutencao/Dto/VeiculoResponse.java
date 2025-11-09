package br.com.autocare.manutencao.Dto;

import br.com.autocare.manutencao.Enum.TipoCombustivel;
import br.com.autocare.manutencao.Enum.TipoVeiculo;
import br.com.autocare.manutencao.Model.Veiculo;

public class VeiculoResponse {

    private String placa;
    private String marca;
    private String modelo;
    private String cor;
    private TipoVeiculo tipoVeiculo;
    private int anoFabricacao;
    private TipoCombustivel tipoCombustivel;
    private int anoModelo;
    private Long idProprietario;

    public VeiculoResponse() {
    }

    public VeiculoResponse(Veiculo veiculo) {
        this.placa = veiculo.getPlaca();
        this.marca = veiculo.getMarca();
        this.modelo = veiculo.getModelo();
        this.cor = veiculo.getCor();
        this.tipoVeiculo = veiculo.getTipoVeiculo();
        this.anoFabricacao = veiculo.getAnoFabricacao();
        this.tipoCombustivel = veiculo.getTipoCombustivel();
        this.anoModelo = veiculo.getAnoModelo();
        this.idProprietario = veiculo.getIdProprietario();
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

    public int getAnoFabricacao() {
        return anoFabricacao;
    }

    public void setAnoFabricacao(int anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    public TipoCombustivel getTipoCombustivel() {
        return tipoCombustivel;
    }

    public void setTipoCombustivel(TipoCombustivel tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
    }

    public int getAnoModelo() {
        return anoModelo;
    }

    public void setAnoModelo(int anoModelo) {
        this.anoModelo = anoModelo;
    }

    public Long getIdProprietario() {
        return idProprietario;
    }

    public void setIdProprietario(Long idProprietario) {
        this.idProprietario = idProprietario;
    }
}
