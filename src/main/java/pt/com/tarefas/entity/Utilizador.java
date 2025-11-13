package pt.com.tarefas.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "utilizador")
@Table(name = "utilizador")

public class Utilizador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String email;
    private String telefone;

    @OneToMany(mappedBy = "utilizador")
    private List<Convidado> convites;

    @OneToMany(mappedBy = "criador")
    private List<Tarefa> tarefasCriadas;

}
