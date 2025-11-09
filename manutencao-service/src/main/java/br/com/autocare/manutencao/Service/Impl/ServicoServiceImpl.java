package br.com.autocare.manutencao.Service.Impl;

import br.com.autocare.manutencao.Dto.ServicoRequest;
import br.com.autocare.manutencao.Dto.ServicoResponse;
import br.com.autocare.manutencao.Dto.ServicoUpdateMecanico;
import br.com.autocare.manutencao.Dto.VerificaMecanicoProprietario;
import br.com.autocare.manutencao.Enum.StatusServico;
import br.com.autocare.manutencao.Infra.exceptions.DatabaseException;
import br.com.autocare.manutencao.Infra.exceptions.ErroDesconhecidoException;
import br.com.autocare.manutencao.Infra.exceptions.NotFoundException;
import br.com.autocare.manutencao.Model.Servico;
import br.com.autocare.manutencao.Repository.ServicoRep;
import br.com.autocare.manutencao.Service.ServicoService;
import br.com.autocare.manutencao.Service.VeiculoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.NoSuchElementException;


@Service
public class ServicoServiceImpl implements ServicoService {

    private final Logger log = LoggerFactory.getLogger(ServicoServiceImpl.class);
    private final ServicoRep servicoRep;
    private final VeiculoService veiculoService;
    private final RestTemplate restTemplate;

    @Override
    public ResponseEntity<ServicoResponse> createservico(ServicoRequest request) {
        try {
            restTemplate.postForEntity("http://localhost:8080/auth-service/cadastro/verificaids", new VerificaMecanicoProprietario(request.idMecanico(), request.idProprietario()), Void.class);

            Servico servico = servicoRep.save(criarServico(request));
            log.info("Servico criado com sucesso!");
            return ResponseEntity.status(HttpStatus.CREATED).body(new ServicoResponse(servico));
        } catch (NoSuchElementException e) {
            throw new NotFoundException("Veiculo não encontrado");
        } catch (HttpClientErrorException.NotFound e) {
            throw new NotFoundException("Proprietário ou mecânico não existe");
        } catch (HttpClientErrorException e) {
            throw new RuntimeException("Erro ao verificar IDs: " + e.getStatusCode());
        } catch (DataIntegrityViolationException e) {
            log.error("Erro ao criar servico", e);
            throw new DatabaseException("Erro ao criar servico");
        } catch (Exception e) {
            log.error("Erro ao criar servico", e);
            throw new ErroDesconhecidoException("Erro desconhecido ao criar o Servico: " + request.tipoServico());
        }
    }

    @Override
    public ResponseEntity<ServicoResponse> findById(Long id) {
        return ResponseEntity.ok(new ServicoResponse(servicoRep.findById(id).orElseThrow(() -> new NotFoundException("Servico não encontrado"))));
    }

    @Override
    public ResponseEntity<Page<ServicoResponse>> findAll(Pageable pageable) {
        return ResponseEntity.ok(servicoRep.findAll(pageable).map(ServicoResponse::new));
    }

    @Override
    public ResponseEntity<Page<ServicoResponse>> findAllByMecanico(Long id, Pageable pageable) {
        return ResponseEntity.ok(servicoRep.findAllByIdMecanico(id, pageable).map(ServicoResponse::new));
    }

    @Override
    public ResponseEntity<Page<ServicoResponse>> findAllByEmAguardoMecanico(Long id, Pageable pageable) {
        return ResponseEntity.ok(servicoRep.findAllByIdMecanicoAndStatus(pageable, id, String.valueOf(StatusServico.EM_AGUARDO)).map(ServicoResponse::new));
    }

    @Override
    public ResponseEntity<ServicoResponse> updateStatusServico(Long id, ServicoUpdateMecanico servicoUpdateMecanico) {
        try {
            Servico servico = atualizarStatusServico(id, servicoUpdateMecanico);
            return ResponseEntity.ok(new ServicoResponse(servico));
        } catch (Exception e) {
            log.error("Erro ao atualizar servico", e);
            throw new ErroDesconhecidoException("Erro desconhecido ao atualizar servico");
        }
    }

    @Override
    public ResponseEntity<Page<ServicoResponse>> findAllByCliente(Long id, Pageable pageable) {
        return ResponseEntity.ok(servicoRep.findAllByIdProprietario(id, pageable).map(ServicoResponse::new));
    }

    private Servico criarServico(ServicoRequest request) {
        Servico servico = new Servico(request);
        servico.setVeiculo(veiculoService.findByid(request.idVeiculo()));
        return servico;
    }

    private Servico atualizarStatusServico(long id, ServicoUpdateMecanico servicoUpdateMecanico) {
        Servico servico = servicoRep.findById(id).orElseThrow(() -> new NotFoundException("Servico do id: " + id + " não encontrado!"));
        servico.setStatus(servicoUpdateMecanico.status());
        return servico;
    }

    public ServicoServiceImpl(ServicoRep servicoRep, VeiculoService veiculoService, RestTemplate restTemplate) {
        this.servicoRep = servicoRep;
        this.veiculoService = veiculoService;
        this.restTemplate = restTemplate;
    }
}
