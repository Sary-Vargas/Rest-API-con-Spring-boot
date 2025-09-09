package com.crud.crud3.exception;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class DocenteNotFoundException extends RuntimeException{
    public DocenteNotFoundException(Long id){
        super(" No se encontro el docente con ID: "+ id);
    }

}
