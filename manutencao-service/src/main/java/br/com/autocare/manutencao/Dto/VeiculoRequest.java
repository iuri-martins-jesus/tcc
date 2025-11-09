package br.com.autocare.manutencao.Dto;

import br.com.autocare.manutencao.Enum.TipoCombustivel;
import br.com.autocare.manutencao.Enum.TipoVeiculo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record VeiculoRequest(@NotBlank(message = "Placa do veiculo, não pode ser null") String placa,
                             String marca, String modelo,
                             TipoCombustivel tipoCombustivel,
                             TipoVeiculo tipoVeiculo,
                             @NotBlank(message = "Cor do veiculo, não pode ser null") String cor,
                             int anoFabricacao,
                             int anoModelo,
                             @NotNull(message = "ID do proprietario, não pode ser null") Long idProprietario) {
}
