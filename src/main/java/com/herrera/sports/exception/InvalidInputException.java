package com.herrera.sports.exception;

public class InvalidInputException extends RuntimeException {
    public InvalidInputException(String mensaje) {
        super(mensaje);
    }

    public InvalidInputException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
