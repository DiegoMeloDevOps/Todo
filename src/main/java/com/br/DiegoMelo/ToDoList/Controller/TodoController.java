package com.br.DiegoMelo.ToDoList.Controller;

import com.br.DiegoMelo.ToDoList.Dto.TodoDto;
import com.br.DiegoMelo.ToDoList.Service.TodoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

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
    public void CriarTodo(@Valid @RequestBody TodoDto todoDto){
        todoService.CriarTarefa(todoDto);
    }

}
