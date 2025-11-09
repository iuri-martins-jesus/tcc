package br.com.autocare.manutencao.Controller;

import br.com.autocare.manutencao.Dto.VeiculoRequest;
import br.com.autocare.manutencao.Dto.VeiculoResponse;
import br.com.autocare.manutencao.Service.VeiculoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("veiculo")
public class VeiculoController {

    private final VeiculoService veiculoService;

    @PostMapping
    public ResponseEntity<VeiculoResponse> createVeiculo(@Valid @RequestBody VeiculoRequest veiculoDto) {
        return veiculoService.createVeiculo(veiculoDto);
    }

    @GetMapping("{idProprietario}")
    public ResponseEntity<Page<VeiculoResponse>> findAllPage(Pageable pageable, @PathVariable(name = "idProprietario") Long id) {
        return veiculoService.findByID(pageable, id);
    }

    public VeiculoController(VeiculoService veiculoService) {
        this.veiculoService = veiculoService;
    }
}
