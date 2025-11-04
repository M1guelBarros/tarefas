package pt.com.tarefas.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import pt.com.tarefas.dto.UtilizadorDTO;
import pt.com.tarefas.entity.Utilizador;

import java.util.List;

@Mapper(componentModel = "spring", unmappedSourcePolicy = ReportingPolicy.IGNORE)

public interface UtilizadorMapper {


    UtilizadorDTO toDTO(Utilizador utilizador);

    Utilizador toEntity(UtilizadorDTO utilizadorDTO);

    List<UtilizadorDTO> toDTOList(List<Utilizador> entities);

}
