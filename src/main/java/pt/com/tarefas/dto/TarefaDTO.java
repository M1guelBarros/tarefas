package pt.com.tarefas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Data

public class TarefaDTO {

    private Long id;

    @NotBlank(message = "Titulo é obrigatorio")
    @Size(min = 5, max = 25, message = "Min caracteres 5 e Max 25")
    private String titulo;

    @NotBlank(message = "Descrição é obrigatorio")
    private String descricao;

    @NotBlank(message = "Local é obrigatório")
    private String local;

    @NotNull(message = "Data é obrigatorio")
    private LocalDateTime dataHora;

    @NotNull(message = "Lista de Convidados não pode ser vazia")
    private List<String> convidados;

    @NotNull(message = "Tem que haver um Criador")
    private UtilizadorDTO criador;

}
