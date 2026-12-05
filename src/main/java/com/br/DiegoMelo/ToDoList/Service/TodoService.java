package com.br.DiegoMelo.ToDoList.Service;


import com.br.DiegoMelo.ToDoList.Database.Entity.ToDoListEntity;
import com.br.DiegoMelo.ToDoList.Database.Repository.TodoRepository;
import com.br.DiegoMelo.ToDoList.Dto.TodoDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

// identicamos esta classe como o service , que sera responsavel por aplicar as regras de negocio
@Service
// metodo necessario para injeção de dependencia
@RequiredArgsConstructor
public class TodoService {
    // a injeção de depedência se cria atraves de uma constante , desta forma desde o momento da criação ela não sera modificada
    // desta forma temos uma baixa dependencia no sentido que se fizermos modificações no repository não quebrara nossa aplicação
    private final TodoRepository todoRepository;

    public ToDoListEntity CriarTarefa(TodoDto todoDto){

        // estou passando os atributos do objeto dto para o todoEntity desta forma,
        // o usuario não ira colocar diretamente os dados no repository interagindo diretamente com a tabela e o banco de dados

       return todoRepository.save(ToDoListEntity.builder()
                        .nome(todoDto.getNome())
                        .dataCriacao(todoDto.getDataCriacao())
                        .concluido(todoDto.isConcluido())
                .build());
    }


}
