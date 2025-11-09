package br.com.autocare.manutencao.Dto;

import br.com.autocare.manutencao.Enum.TipoServico;
import jakarta.validation.constraints.NotNull;

public record ServicoRequest(@NotNull(message = "Escolha o tipo do Serviço") TipoServico tipoServico,
                             String descricao,
                             @NotNull(message = "id do veiculo não pode ser nullo") Long idVeiculo,
                             @NotNull(message = "id do mecanico não pode ser nullo") Long idMecanico,
                             @NotNull(message = "id do proprietario não pode ser nullo") Long idProprietario) {
}
