package br.com.autocare.manutencao.Dto;

import br.com.autocare.manutencao.Enum.StatusServico;

public record ServicoUpdateMecanico(StatusServico status, Long idServico) {
}
