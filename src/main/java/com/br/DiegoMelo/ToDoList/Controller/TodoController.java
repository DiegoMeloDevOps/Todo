package com.br.DiegoMelo.ToDoList.Controller;

import com.br.DiegoMelo.ToDoList.Dto.TodoDtoRequest;
import com.br.DiegoMelo.ToDoList.Dto.TodoDtoResponse;
import com.br.DiegoMelo.ToDoList.Service.TodoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
// anotação para validar os campos
@Validated

@RestController
@RequestMapping("v1/todo")
public class TodoController {
    // injeção de dependencia do service
    private final TodoService todoService;

    // requisição do tipo Post, para criar a tarefa
    @PostMapping
    // retorne o Status 201 de criação
    @ResponseStatus(HttpStatus.CREATED)
    public void criarTodo(@Valid @RequestBody TodoDtoRequest todoDto){
        todoService.criarTarefa(todoDto);
    }

    // buscar todas tarefas
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<TodoDtoResponse> listarTodo(){
        return todoService.listaTarefas();
    }

    //buscar por id
    @GetMapping("/{id}")// passamos um parametro com um valor que sera do id
    @ResponseStatus(HttpStatus.OK)
    // informamos que ele obtera o valor do Id atraves do parametro passada na url
    // Informamos isso atraves do PathVariable
    public Optional<TodoDtoResponse> buscarId(@PathVariable Long id){
        return todoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public void atualizarTarefa(@Valid @RequestBody TodoDtoRequest todoDtoRequest, @PathVariable Long id){
        todoService.atualizarTarefa(todoDtoRequest,id);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarTarefa(@PathVariable Long id){
        todoService.deletarTarefa(id);
    }
}
