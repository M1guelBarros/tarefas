package pt.com.tarefas.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import pt.com.tarefas.dto.TarefaDTO;
import pt.com.tarefas.entity.Tarefa;
import pt.com.tarefas.entity.Utilizador;
import pt.com.tarefas.entity.Convidado;
import java.util.List;

@Mapper(componentModel = "spring", unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface TarefaMapper {

    @Mapping(target = "convidados", ignore = true)
    TarefaDTO toDTO(Tarefa tarefa);

    @Mapping(target = "convidados", ignore = true)
    Tarefa toEntity(TarefaDTO tarefaDTO);

    List<TarefaDTO> toDTOList(List<Tarefa> tarefas);
    //List<Tarefa> toEntityList(List<TarefaDTO> tarefasDTO);
}
