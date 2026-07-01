package com.example.exam.util;

import org.springframework.http.HttpStatus;

public class IdNoEncontradoException  extends Exception{

public IdNoEncontradoException(long id){
super ("ID" + id+"id no encontrado");
}

    public IdNoEncontradoException(HttpStatus httpStatus, String id) {


    }
}
