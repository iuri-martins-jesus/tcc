package br.com.autocare.manutencao.Service;

import br.com.autocare.manutencao.Dto.VeiculoRequest;
import br.com.autocare.manutencao.Dto.VeiculoResponse;
import br.com.autocare.manutencao.Model.Veiculo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

public interface VeiculoService {
    ResponseEntity<VeiculoResponse> createVeiculo(VeiculoRequest veiculoDto);
    ResponseEntity<Page<VeiculoResponse>> findByID(Pageable pageable, Long idProprietario);

    Veiculo findByid(Long id);
}
