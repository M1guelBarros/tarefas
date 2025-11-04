package pt.com.tarefas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pt.com.tarefas.entity.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

}
