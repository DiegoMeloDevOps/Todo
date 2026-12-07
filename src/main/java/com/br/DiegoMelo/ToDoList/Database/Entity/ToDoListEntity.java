package com.br.DiegoMelo.ToDoList.Database.Entity;

import com.br.DiegoMelo.ToDoList.Enums.StatusTarefa;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

// anotações lombok para gerar getter,setters e construtores com e sem os paramentros
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
// é uma entidade, uma classe java que representa uma tabela no banco de dados
@Entity
// criando a tabela com o nome tarefa
@Table(name = "tarefa")
public class ToDoListEntity {

    // este atributo sera o Id , o Id sera ggerado automaticamente a cada nova inserção no banco de dados
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // anotação dizendo que este campo não popde ficar vazio
    @NotBlank(message = "Nome não pode ficar vazio!")
    private String nome;
    // neste caso não pode ficar nulo
    @NotNull(message = "Data tem que ser preenchida corretamente e não pode ficar vazia!")
    private LocalDate dataCriacao;
    @Enumerated(EnumType.STRING)
    private StatusTarefa status;
    private String descricao;


}
