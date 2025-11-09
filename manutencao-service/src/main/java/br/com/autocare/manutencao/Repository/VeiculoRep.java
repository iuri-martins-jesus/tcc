package br.com.autocare.manutencao.Repository;

import br.com.autocare.manutencao.Model.Veiculo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VeiculoRep extends CrudRepository<Veiculo, Long> {
    Page<Veiculo> findByIdProprietario(Long idProprietario, Pageable pageable);
}
