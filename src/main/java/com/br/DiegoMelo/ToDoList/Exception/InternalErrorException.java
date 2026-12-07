package com.br.DiegoMelo.ToDoList.Exception;

public class InternalErrorException extends  RuntimeException{

    public InternalErrorException ( String mensagem){
        super(mensagem);
    }

}
