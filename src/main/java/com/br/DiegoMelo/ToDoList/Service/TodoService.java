package com.br.DiegoMelo.ToDoList.Service;


import com.br.DiegoMelo.ToDoList.Database.Entity.ToDoListEntity;
import com.br.DiegoMelo.ToDoList.Database.Repository.TodoRepository;
import com.br.DiegoMelo.ToDoList.Dto.TodoDtoRequest;
import com.br.DiegoMelo.ToDoList.Dto.TodoDtoResponse;
import com.br.DiegoMelo.ToDoList.Exception.BadRequestException;
import com.br.DiegoMelo.ToDoList.Exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

// identicamos esta classe como o service , que sera responsavel por aplicar as regras de negocio
@Service
// metodo necessario para injeção de dependencia
@RequiredArgsConstructor
public class TodoService {
    // a injeção de depedência se cria atraves de uma constante , desta forma desde o momento da criação ela não sera modificada
    // desta forma temos uma baixa dependencia no sentido que se fizermos modificações no repository não quebrara nossa aplicação
    private final TodoRepository todoRepository;

    // criar tarefa
    public ToDoListEntity criarTarefa(TodoDtoRequest todoDto){

        // estou passando os atributos do objeto dto para o todoEntity desta forma,
        // o usuario não ira colocar diretamente os dados no repository interagindo diretamente com a tabela e o banco de dados

       return todoRepository.save(ToDoListEntity.builder()
                        .nome(todoDto.getNome())
                        .dataCriacao(todoDto.getDataCriacao())
                        .status(todoDto.getStatus())
                       .descricao(todoDto.getDescricao())
                .build());
    }
    // listar todas as tarefas
    public List<TodoDtoResponse> listaTarefas(){
        // chamei um TodoDtoResponse pois o dto normal não possui Id por isso criei um que possuia esse atributo
       return todoRepository.findAll().stream().map(tarefa -> TodoDtoResponse.builder()
                // aqui estamos fazendo uma inversão, transformando uma entity em DTO e passando o Id da entity ao DtoResponse
               .id(tarefa.getId())
               .nome(tarefa.getNome())
               .dataCriacao(tarefa.getDataCriacao())
               .status(tarefa.getStatus())
                       .descricao(tarefa.getDescricao())
               .build())
               .toList();

    }

    // buscar por id
    public Optional<TodoDtoResponse> buscarPorId(Long id){

        if (!todoRepository.existsById(id)){
            throw new NotFoundException("ID "+ id + " NÃO ENCONTRADO!");
        }

        // como o optional retorna um tipo entity precisamos fazer um casting para um DtoResponse
        return todoRepository.findById(id).map(tarefa -> new TodoDtoResponse(
                tarefa.getId(),
                tarefa.getNome(),
                tarefa.getDataCriacao(),
                tarefa.getStatus(),
                tarefa.getDescricao()
                ));

    }
    // atualizar
    // recebemos um DtoRequest (nao possui id), o id sera passado no segundo parametro
    public void atualizarTarefa(TodoDtoRequest todoDtoRequest,Long id) throws NotFoundException, BadRequestException {


        // recebemos a entity do banco de dados atraves do metodo find by id
        ToDoListEntity tarefa = todoRepository.findById(id).orElseThrow(() -> new NotFoundException("Tarefa não Encontrada"));
        //quando o banco de dados encontrar o id o objeto passara a ser o mesmo "objeto" armazenado do banco de dados

        // e aqui atualizamos os valores dele
        tarefa.setNome(todoDtoRequest.getNome());
        tarefa.setDataCriacao(todoDtoRequest.getDataCriacao());
        tarefa.setStatus(todoDtoRequest.getStatus());
        tarefa.setDescricao(todoDtoRequest.getDescricao());

        // e confirmamos salvando no banco de dados
        todoRepository.save(tarefa);

    }
    // deletar tarefa
    public void deletarTarefa(Long id) throws NotFoundException{

        if (!todoRepository.existsById(id)){
            throw new NotFoundException("ID "+ id + "NÃO ENCONTRADO!");
        }

        todoRepository.deleteById(id);

    }

}
