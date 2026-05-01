package com.example.zoo.exception;


public class InvalidTicketException extends RuntimeException{

    public InvalidTicketException(String message){
        super(message);
    }
}
