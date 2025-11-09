package br.com.autocare.email.Repository;

import br.com.autocare.email.Model.EmailModel;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface EmailRepository extends CrudRepository<EmailModel, UUID> {
}
