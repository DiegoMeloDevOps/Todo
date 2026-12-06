package com.br.DiegoMelo.ToDoList.Service;


import com.br.DiegoMelo.ToDoList.Database.Entity.ToDoListEntity;
import com.br.DiegoMelo.ToDoList.Database.Repository.TodoRepository;
import com.br.DiegoMelo.ToDoList.Dto.TodoDtoRequest;
import com.br.DiegoMelo.ToDoList.Dto.TodoDtoResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

// identicamos esta classe como o service , que sera responsavel por aplicar as regras de negocio
@Service
// metodo necessario para injeção de dependencia
@RequiredArgsConstructor
public class TodoService {
    // a injeção de depedência se cria atraves de uma constante , desta forma desde o momento da criação ela não sera modificada
    // desta forma temos uma baixa dependencia no sentido que se fizermos modificações no repository não quebrara nossa aplicação
    private final TodoRepository todoRepository;

    public ToDoListEntity criarTarefa(TodoDtoRequest todoDto){

        // estou passando os atributos do objeto dto para o todoEntity desta forma,
        // o usuario não ira colocar diretamente os dados no repository interagindo diretamente com a tabela e o banco de dados

       return todoRepository.save(ToDoListEntity.builder()
                        .nome(todoDto.getNome())
                        .dataCriacao(todoDto.getDataCriacao())
                        .status(todoDto.getStatus())
                .build());
    }

    public List<TodoDtoResponse> listaTarefas(){
        // chamei um TodoDtoResponse pois o dto normal não possui Id por isso criei um que possuia esse atributo
       return todoRepository.findAll().stream().map(tarefa -> TodoDtoResponse.builder()
                // aqui estamos fazendo uma inversão, transformando uma entity em DTO e passando o Id da entity ao DtoResponse
               .id(tarefa.getId())
               .nome(tarefa.getNome())
               .dataCriacao(tarefa.getDataCriacao())
               .status(tarefa.getStatus())
               .build())
               .toList();

    }


}
