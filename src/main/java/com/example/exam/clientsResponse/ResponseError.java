package com.example.exam.clientsResponse;

import org.springframework.http.HttpStatus;

public class ResponseError extends Exception{
    private HttpStatus codigoError;
    private String notificacionError;
    private String tiempo;

    public ResponseError(HttpStatus codigoError, String notificacionError, String tiempo) {
  this.codigoError=codigoError;
  this.notificacionError=notificacionError;
  this.tiempo=tiempo;
    }


    public HttpStatus getCodigoError() {
        return codigoError;
    }

    public void setCodigoError(HttpStatus codigoError) {
        this.codigoError = codigoError;
    }

    public String getNotificacionError() {
        return notificacionError;
    }

    public void setNotificacionError(String notificacionError) {
        this.notificacionError = notificacionError;
    }

    public String getTiempo() {
        return tiempo;
    }

    public void setTiempo(String tiempo) {
        this.tiempo = tiempo;
    }
}
