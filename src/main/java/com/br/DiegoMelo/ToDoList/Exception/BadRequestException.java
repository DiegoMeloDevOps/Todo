package com.br.DiegoMelo.ToDoList.Exception;

// esta herdando da classe de exceções seus metodos
public class BadRequestException extends RuntimeException{

    // criamos um construtor da classe que recebe uma mensagem
    public BadRequestException(String mensagem){
        // e passa essa mensagem para a classe pai "runtime"
        // assim qndo dermos .getmessage() obteremos a mensagem digitada
        super(mensagem);
    }

}
