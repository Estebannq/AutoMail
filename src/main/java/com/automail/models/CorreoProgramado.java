package com.automail.models;

import java.time.LocalDateTime;

public class CorreoProgramado {

    private Correo correo;
    private LocalDateTime fechaEnvio;
    private String estado;

    public CorreoProgramado(Correo correo,
                            LocalDateTime fechaEnvio) {

        if (fechaEnvio.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                    "La fecha de envío no puede estar en el pasado"
            );
        }

        this.correo = correo;
        this.fechaEnvio = fechaEnvio;
        this.estado = "PENDIENTE";
    }

    public Correo getCorreo() {
        return correo;
    }

    public LocalDateTime getFechaEnvio() {
        return fechaEnvio;
    }

    public String getEstado() {
        return estado;
    }

    public boolean listoParaEnviar() {
        return estado.equals("PENDIENTE")
                && !LocalDateTime.now().isBefore(fechaEnvio);
    }

    public void marcarEnviado() {
        estado = "ENVIADO";
    }

    public void marcarFallido() {
        estado = "FALLIDO";
    }

    public void cancelar() {
        if (estado.equals("PENDIENTE")) {
            estado = "CANCELADO";
        }
    }
}