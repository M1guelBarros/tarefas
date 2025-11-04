package pt.com.tarefas.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data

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
    public List<Convidado> convites;

    @OneToMany(mappedBy = "criador")
    public List<Tarefa> tarefasCriadas;

}
