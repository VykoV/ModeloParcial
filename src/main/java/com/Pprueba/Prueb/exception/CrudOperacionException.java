package com.Pprueba.Prueb.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class CrudOperacionException extends RuntimeException{
    public CrudOperacionException(String mensaje){
        super(mensaje);
    }
}
