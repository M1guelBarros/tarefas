package pt.com.tarefas.dto;


import lombok.Data;

@Data
public class UtilizadorDTO {

    private Long id;
    private String nome;
    private String email;
    private String telefone;

}
