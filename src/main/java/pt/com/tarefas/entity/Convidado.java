package pt.com.tarefas.entity;

import jakarta.persistence.*;
import lombok.*;


@Data
@Entity(name = "convidado")
@Table(name = "convidado")
@RequiredArgsConstructor
@NoArgsConstructor

public class Convidado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "tarefaId")
    private Tarefa tarefa;

    @NonNull
    @ManyToOne
    @JoinColumn(name = "utilizadorId")
    private Utilizador utilizador;


}
