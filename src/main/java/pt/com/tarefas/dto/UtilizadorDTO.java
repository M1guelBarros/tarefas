package pt.com.tarefas.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UtilizadorDTO {

    private Long id;
    private String nome;
    private String email;
    private String telefone;

}
