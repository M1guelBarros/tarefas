package pt.com.tarefas.service;


import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pt.com.tarefas.dto.TarefaDTO;
import pt.com.tarefas.dto.UtilizadorDTO;
import pt.com.tarefas.entity.Convidado;
import pt.com.tarefas.entity.Utilizador;
import pt.com.tarefas.exception.UtilizadorNotFound;
import pt.com.tarefas.mapper.TarefaMapper;
import pt.com.tarefas.mapper.UtilizadorMapper;
import pt.com.tarefas.repository.ConvidadoRepository;
import pt.com.tarefas.repository.UtilizadorRepository;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UtilizadorService {

    @Autowired
    private UtilizadorRepository utilizadorRepository;

    @Autowired
    private ConvidadoRepository convidadoRepository;

    @Autowired
    private TarefaMapper tarefaMapper;

    @Autowired
    private UtilizadorMapper utilizadorMapper;


    public UtilizadorDTO adicionarUtilizador(UtilizadorDTO utilizadorDTO) {
        Utilizador utilizador = utilizadorMapper.toEntity(utilizadorDTO);
        return utilizadorMapper.toDTO(utilizadorRepository.save(utilizador));
    }

    public List<UtilizadorDTO> recuperarUtilizadores() {
        return utilizadorMapper.toDTOList(utilizadorRepository.findAll());
    }

    public List<Utilizador> convidadoExistente(List<String> email) {
        List<Utilizador> utilizadoresEncontrados = email.stream()
                .map(utilizadorRepository::findByEmail)
                .flatMap(Optional::stream)
                .collect(Collectors.toList());
        return utilizadoresEncontrados;
    }

    @Transactional
    public UtilizadorDTO atualizarUtilizador(Long id, UtilizadorDTO atualizado) {
        Utilizador utilizador = utilizadorRepository.findById(id).orElseThrow( () -> new UtilizadorNotFound("Utilizador não encontrado"));

        utilizador.setNome(atualizado.getNome());
        utilizador.setTelefone(atualizado.getTelefone());
        utilizador.setEmail(atualizado.getEmail());
        return utilizadorMapper.toDTO(utilizador);
    }

    public List<TarefaDTO> searchTarefasConvidado(Long utilizadorId) {
        List<Convidado> convites = convidadoRepository.findByUtilizadorId(utilizadorId);
        return convites.stream()
                .map(Convidado::getTarefa)
                .map(tarefaMapper::toDTO)
                .collect(Collectors.toList());
    }



}
