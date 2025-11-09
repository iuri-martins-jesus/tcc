package br.com.autocare.manutencao.Service.Impl;

import br.com.autocare.manutencao.Dto.VeiculoRequest;
import br.com.autocare.manutencao.Dto.VeiculoResponse;
import br.com.autocare.manutencao.Infra.exceptions.AnoFabException;
import br.com.autocare.manutencao.Infra.exceptions.DatabaseException;
import br.com.autocare.manutencao.Infra.exceptions.ErroDesconhecidoException;
import br.com.autocare.manutencao.Infra.exceptions.NotFoundException;
import br.com.autocare.manutencao.Model.Veiculo;
import br.com.autocare.manutencao.Repository.VeiculoRep;
import br.com.autocare.manutencao.Service.VeiculoService;
import br.com.autocare.manutencao.utils.FuncoesUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


@Service
public class VeiculoServiceImpl implements VeiculoService {

    private final VeiculoRep veiculoRep;
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public ResponseEntity<VeiculoResponse> createVeiculo(VeiculoRequest veiculoDto) {
        try {
            if(veiculoDto.anoModelo() > FuncoesUtil.retornaProxAno())
                throw new AnoFabException("Ano Modelo não pode ser maior que "+FuncoesUtil.retornaProxAno());
            Veiculo veiculo = new Veiculo(veiculoDto);
            veiculoRep.save(veiculo);
            return ResponseEntity.status(HttpStatus.CREATED).body(new VeiculoResponse(veiculo));
        } catch (DataIntegrityViolationException e) {
            logger.error(e.getMessage());
            throw new DatabaseException(veiculoDto.placa() + " existe um veiculo cadastrado com a mesma placa.");
        } catch (Exception e) {
            logger.error(e.getMessage());
            throw new ErroDesconhecidoException(e.getMessage());
        }
    }

    @Override
    public ResponseEntity<Page<VeiculoResponse>> findByID(Pageable pageable, Long idProprietario) {
        try {
            Page<VeiculoResponse> page = popularPage(pageable, idProprietario);
            return ResponseEntity.status(HttpStatus.OK).body(page);
        } catch (Exception e) {
            logger.error(e.getMessage());
            throw new ErroDesconhecidoException("Erro desconhecido, entre em contato!");
        }
    }

    @Override
    public Veiculo findByid(Long id){
       return veiculoRep.findById(id).get();
    }

    private Page<VeiculoResponse> popularPage(Pageable pageable, Long idProprietario) {
        return veiculoRep.findByIdProprietario(idProprietario, pageable).map(VeiculoResponse::new);
    }

    public VeiculoServiceImpl(VeiculoRep veiculoRep) {
        this.veiculoRep = veiculoRep;
    }
}
