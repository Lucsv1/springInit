package com.llsoftwares.java_teste.exception;

public class EventFullException extends RuntimeException {

    public EventFullException() {
        super("Nao encontrado");
    }

    public EventFullException(String message){super(message);}
}
