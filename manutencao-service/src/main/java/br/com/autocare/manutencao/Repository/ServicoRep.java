package br.com.autocare.manutencao.Repository;

import br.com.autocare.manutencao.Model.Servico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServicoRep extends CrudRepository<Servico, Long> {
    Page<Servico> findAll(Pageable pageable);
    Page<Servico> findAllByIdMecanico(Long idMecanico, Pageable pageable);
    Page<Servico> findAllByIdMecanicoAndStatus(Pageable pageable, Long idMecanico, String status);
    Page<Servico> findAllByIdProprietario(Long idProprietario, Pageable pageable);
}
