package com.herrera.sports.dto;

public class HealthResponse {
    private String status;
    private String mensaje;

    public HealthResponse() {
    }

    public HealthResponse(String status, String mensaje) {
        this.status = status;
        this.mensaje = mensaje;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}
