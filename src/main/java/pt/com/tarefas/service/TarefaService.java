package pt.com.tarefas.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pt.com.tarefas.dto.TarefaDTO;
import pt.com.tarefas.entity.Convidado;
import pt.com.tarefas.entity.Tarefa;
import pt.com.tarefas.entity.Utilizador;
import pt.com.tarefas.exception.TarefaNotFound;
import pt.com.tarefas.mapper.TarefaMapper;
import pt.com.tarefas.repository.TarefaRepository;
import pt.com.tarefas.repository.UtilizadorRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TarefaService {

    @Autowired
    private TarefaRepository tarefaRepository;

    @Autowired
    private UtilizadorService utilizadorService;

    @Autowired
    private TarefaMapper tarefaMapper;

    public TarefaDTO recuperarTarefa(Long id) {
        Optional<Tarefa> tarefaOp = tarefaRepository.findById(id);
        Tarefa tarefa = tarefaOp.orElseThrow(() -> new TarefaNotFound("Tarefa c/ ID " + id + " não encontrado"));
        return tarefaMapper.toDTO(tarefa);
    }

    public TarefaDTO adicionarTarefa(TarefaDTO tarefa) {
        Tarefa tarefaEntity = tarefaMapper.toEntity(tarefa);

        List<Utilizador> utilizadoresConvidados = utilizadorService.convidadoExistente(tarefa.getConvidados());
        List<Convidado> convidados = utilizadoresConvidados.stream()
                .map(utilizador -> new Convidado(tarefaEntity, utilizador))
                .collect(Collectors.toList());
        tarefaEntity.setConvidados(convidados);

         return tarefaMapper.toDTO(tarefaRepository.save(tarefaEntity));
    }

    public List<TarefaDTO> recuperaTarefas() {
        return tarefaMapper.toDTOList(tarefaRepository.findAll());
    }

    public TarefaDTO atualizarTarefa(Long id, TarefaDTO tarefa) {
        Tarefa tarefaEntity = tarefaMapper.toEntity(tarefa);
        Optional<Tarefa> tarefaOp = tarefaRepository.findById(id);
        if (tarefaOp.isPresent()) {
            tarefaEntity.setId(id);
            return tarefaMapper.toDTO(tarefaRepository.save(tarefaEntity));
        }
        throw new TarefaNotFound("Tarefa c/ ID " + id + " não encontrado");
    }

    public void apagarTarefa(Long id) {
        if (!tarefaRepository.existsById(id)) {
            throw new TarefaNotFound("Tarefa c/ ID " + id + " não encontrado");
        }
        tarefaRepository.deleteById(id);
    }

}
