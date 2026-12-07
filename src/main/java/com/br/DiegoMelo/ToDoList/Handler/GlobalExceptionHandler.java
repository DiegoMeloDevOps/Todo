package com.br.DiegoMelo.ToDoList.Handler;

import com.br.DiegoMelo.ToDoList.Exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;

// estamos dizendo ao framework que esta é a classe responsavel para tratar as exceções
@RestControllerAdvice
public class GlobalExceptionHandler {

    // aqui falamos qual exceção cada metodo ira tratar
    @ExceptionHandler(NotFoundException.class)
    // chamamos a entidade que representa uma resposta Http, e conseguimos controlar seus status e corpo da resposta
    public ResponseEntity<String> handleNotFound(NotFoundException ex){
        // retornamos o status e uma mensagem que sera atribuida no corpo qndo chamarmos o metodo que trata e exceção!
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());

    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<String> handleBadRequest(BadRequestException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }

    @ExceptionHandler(InternalErrorException.class)
    public ResponseEntity<String> handleInternalError(InternalErrorException ex){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
    }

    @ExceptionHandler(NotReadableException.class)
    public ResponseEntity<String> handlerNotReadableException(NotReadableException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }



}
