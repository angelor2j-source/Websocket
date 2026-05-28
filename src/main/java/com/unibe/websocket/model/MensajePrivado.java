package com.unibe.websocket.model;

public class MensajePrivado {
    private String destino;
    private String mensaje;


    public MensajePrivado() {}

    public MensajePrivado(String destino, String mensaje) {
        this.destino = destino;
        this.mensaje = mensaje;
    }

    // Getters y Setters obligatorios
    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
}