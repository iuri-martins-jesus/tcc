package br.com.autocare.manutencao.Controller;

import br.com.autocare.manutencao.Dto.ServicoRequest;
import br.com.autocare.manutencao.Dto.ServicoResponse;
import br.com.autocare.manutencao.Dto.ServicoUpdateMecanico;
import br.com.autocare.manutencao.Service.ServicoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("servico")
public class ServicoController {

    private final ServicoService servicoService;

    @PostMapping
    public ResponseEntity<ServicoResponse> createServico(@Valid @RequestBody ServicoRequest request) {
        return servicoService.createservico(request);
    }

    @GetMapping("{id}")
    public ResponseEntity<ServicoResponse> getAllServicos(@PathVariable Long id) {
        return servicoService.findById(id);
    }

    @GetMapping("findall")
    public ResponseEntity<Page<ServicoResponse>> getAllServicosAdmin(Pageable pageable) {
        return servicoService.findAll(pageable);
    }

    @GetMapping("cliente/{id}")
    public ResponseEntity<Page<ServicoResponse>> getAllServicosByCliente(
            @PathVariable Long id, Pageable pageable) {
        return servicoService.findAllByCliente(id, pageable);
    }

    @GetMapping("mecanico/{id}")
    public ResponseEntity<Page<ServicoResponse>> getAllServicosByMecanico(@PathVariable Long id, Pageable pageable) {
        return servicoService.findAllByMecanico(id, pageable);
    }

    @GetMapping("mecanico/servicos/{id}")
    public ResponseEntity<Page<ServicoResponse>> getAllServicosEmAguardoByMecanico(@PathVariable Long id, Pageable pageable) {
        return servicoService.findAllByEmAguardoMecanico(id, pageable);
    }

    @PatchMapping("mecanico/{id}")
    public ResponseEntity<ServicoResponse> updateStatusServico(@PathVariable Long id, @RequestBody ServicoUpdateMecanico servicoUpdateMecanico) {
        return servicoService.updateStatusServico(id, servicoUpdateMecanico);
    }

    public ServicoController(ServicoService servicoService) {
        this.servicoService = servicoService;
    }
}
