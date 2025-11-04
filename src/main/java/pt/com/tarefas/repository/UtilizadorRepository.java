package pt.com.tarefas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pt.com.tarefas.entity.Utilizador;

import java.util.Optional;

public interface UtilizadorRepository extends JpaRepository<Utilizador, Long> {

    Optional<Utilizador> findByEmail(String email);

}
