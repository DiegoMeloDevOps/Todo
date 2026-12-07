package com.br.DiegoMelo.ToDoList.Dto;

import com.br.DiegoMelo.ToDoList.Enums.StatusTarefa;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

        import java.time.LocalDate;

@Getter
@Setter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
// um Dto é uma classe para que receba os dados do usuario e que
// por meio dela fazemos com que o usuario não interaja diretamente com a tabela
public class TodoDtoRequest {

    // a classe é quase semelhante a entity, ela so não tera seu id
    // pois o usuario não tera como saber qual é o Id da tarefa
    // da mesma forma tem que ter a anotação que os campos não podem ser nulos
    @NotBlank(message = "Nome não pode ficar vazio!")
    private String nome;
    @NotNull(message = "Data tem que ser preenchida corretamente, Não pode ficar Vazia!")
    private LocalDate dataCriacao;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private StatusTarefa status  = StatusTarefa.NAO_CONCLUIDA;
    private String descricao;

}
