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

// como boa pratica não quero passar a entity como resposta, para que o cliente n interaja com os valores da entity
// como o dto tambem n tem o Id eu criei esse atributo que ira receber do postgree o atributo Id
public class TodoDtoResponse {

    private Long id;
    private String nome;
    private LocalDate dataCriacao;
    private StatusTarefa status;
    private String descricao;

}
