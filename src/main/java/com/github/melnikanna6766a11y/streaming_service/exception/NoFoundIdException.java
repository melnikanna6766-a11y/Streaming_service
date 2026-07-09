package com.github.melnikanna6766a11y.streaming_service.exception;

public class NoFoundIdException extends RuntimeException{
    public NoFoundIdException(){
        super("No element with id");
    }

    public NoFoundIdException(String entity, long id) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("No element in ");
        stringBuilder.append(entity);
        stringBuilder.append("with id ");
        stringBuilder.append(id);
        super(stringBuilder.toString());
    }
}
