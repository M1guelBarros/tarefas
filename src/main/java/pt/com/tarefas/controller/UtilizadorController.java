package pt.com.tarefas.controller;


import pt.com.tarefas.dto.TarefaDTO;
import pt.com.tarefas.dto.UtilizadorDTO;
import pt.com.tarefas.service.UtilizadorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/utilizadores")

public class UtilizadorController {

    @Autowired
    private UtilizadorService utilizadorService;


    @GetMapping
    public ResponseEntity<List<UtilizadorDTO>> recuperarUtilizador() {
        return ResponseEntity.status(HttpStatus.OK).body(utilizadorService.recuperarUtilizadores());
    }

    @PostMapping
    public ResponseEntity<UtilizadorDTO> registarUtilizador(@Valid @RequestBody UtilizadorDTO utilizadorDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(utilizadorService.adicionarUtilizador(utilizadorDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UtilizadorDTO> atualizarUtilizador(@PathVariable Long id, @Valid @RequestBody UtilizadorDTO utilizadorDTO) {
        return ResponseEntity.ok(utilizadorService.atualizarUtilizador(id, utilizadorDTO));
    }

    @GetMapping("/{utilizadorId}/convites")
    public ResponseEntity<List<TarefaDTO>> recuperarConvites(@PathVariable Long utilizadorId) {
        return ResponseEntity.ok(utilizadorService.searchTarefasConvidado(utilizadorId));
    }

}
