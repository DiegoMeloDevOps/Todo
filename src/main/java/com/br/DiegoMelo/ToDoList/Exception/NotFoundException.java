package com.br.DiegoMelo.ToDoList.Exception;

public class NotFoundException extends RuntimeException {

    public NotFoundException (String mensagem){
        super(mensagem);
    }

}
