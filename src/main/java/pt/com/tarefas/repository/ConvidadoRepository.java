package pt.com.tarefas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import pt.com.tarefas.entity.Convidado;

import java.util.List;

@EnableJpaRepositories
public interface ConvidadoRepository extends JpaRepository<Convidado, Long> {
    List<Convidado> findByUtilizadorId(Long utilizadorId);
}
