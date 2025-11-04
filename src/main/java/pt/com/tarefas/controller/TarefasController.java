package pt.com.tarefas.controller;


import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.com.tarefas.dto.TarefaDTO;
import pt.com.tarefas.service.TarefaService;

import java.util.List;

@RestController
@RequestMapping("/tarefas")

public class TarefasController {

    @Autowired
    private TarefaService tarefaService;

    @GetMapping("/{id}")
    public ResponseEntity<TarefaDTO> recuperarTarefa(@PathVariable Long id) {
            return ResponseEntity.ok(tarefaService.recuperarTarefa(id));
    }

    @PostMapping
    public ResponseEntity<TarefaDTO> adicionarTarefa(@Valid @RequestBody TarefaDTO tarefa) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tarefaService.adicionarTarefa(tarefa));
    }

    @GetMapping
    public ResponseEntity<List<TarefaDTO>> recuperaTarefas() {
        return ResponseEntity.ok(tarefaService.recuperaTarefas());
    }

    @PutMapping("/{id}")
    public ResponseEntity<TarefaDTO> atualizarTarefa(@PathVariable Long id,@Valid @RequestBody TarefaDTO tarefa) {
         return ResponseEntity.ok(tarefaService.atualizarTarefa(id, tarefa));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagarTarefa(@PathVariable Long id){
        tarefaService.apagarTarefa(id);
        return ResponseEntity.noContent().build();
    }

}
