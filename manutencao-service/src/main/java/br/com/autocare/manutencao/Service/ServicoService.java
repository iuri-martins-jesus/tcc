package br.com.autocare.manutencao.Service;

import br.com.autocare.manutencao.Dto.ServicoRequest;
import br.com.autocare.manutencao.Dto.ServicoResponse;
import br.com.autocare.manutencao.Dto.ServicoUpdateMecanico;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

public interface ServicoService {
    ResponseEntity<ServicoResponse> createservico(@Valid ServicoRequest request);
    ResponseEntity<ServicoResponse> findById(Long id);
    ResponseEntity<Page<ServicoResponse>> findAll(Pageable pageable);

    ResponseEntity<Page<ServicoResponse>> findAllByMecanico(Long id, Pageable pageable);
    ResponseEntity<Page<ServicoResponse>> findAllByEmAguardoMecanico(Long id, Pageable pageable);
    ResponseEntity<ServicoResponse> updateStatusServico(Long id, ServicoUpdateMecanico servicoUpdateMecanico);

    ResponseEntity<Page<ServicoResponse>> findAllByCliente(Long id, Pageable pageable);
}
