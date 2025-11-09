package br.com.autocare.auth.Repository;

import br.com.autocare.auth.Enum.Role;
import br.com.autocare.auth.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);

    boolean existsByIdAndUsuario_TipoUsuario(Long aLong, Role role);

}
