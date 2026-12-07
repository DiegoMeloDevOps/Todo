package com.br.DiegoMelo.ToDoList.Exception;

public class MethodArgumentNotValidException extends RuntimeException{

    public MethodArgumentNotValidException (String mensagem){
        super(mensagem);
    }

}
