package pt.com.tarefas.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import pt.com.tarefas.dto.TarefaDTO;
import pt.com.tarefas.entity.Tarefa;
import java.util.List;

@Mapper(componentModel = "spring", unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface TarefaMapper {
    TarefaDTO toDTO(Tarefa tarefa);
    Tarefa toEntity(TarefaDTO tarefaDTO);

    List<TarefaDTO> toDTOList(List<Tarefa> tarefas);
    List<Tarefa> toEntityList(List<TarefaDTO> tarefasDTO);
}
