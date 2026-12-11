package com.automail.models;

import java.util.ArrayList;
import java.util.List;

public  class Correo {
    private String asunto;
    private String mensaje;
    private List<Destinatario> destinatarios;
    private List<String> archivosAdjuntos;

    public Correo(String asunto, String mensaje){
        this.asunto=asunto;
        this.mensaje=mensaje;
        this.destinatarios= new ArrayList<>();
        this.archivosAdjuntos = new ArrayList<>();
    }
    public String getAsunto(){
        return asunto;
    }
    public String getMensaje(){
        return mensaje;
    }
    public List<Destinatario> getDestinatarios(){
        return List.copyOf(destinatarios);
    }
    public List<String> getArchivosAdjuntos(){
        return List.copyOf(archivosAdjuntos);
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public void agregarDestinatario(Destinatario destinatario) {
        destinatarios.add(destinatario);
    }

    public void eliminarDestinatario(Destinatario destinatario) {
        destinatarios.remove(destinatario);
    }

    public void adjuntarArchivo(String ruta) {
        archivosAdjuntos.add(ruta);
    }

    public boolean esValido() {
        return !destinatarios.isEmpty()
                && asunto != null
                && !asunto.isBlank()
                && mensaje != null
                && !mensaje.isBlank();
    }

    @Override
    public String toString() {
        return "Asunto: " + asunto
                + "\nMensaje: " + mensaje
                + "\nDestinatarios: " + destinatarios
                + "\nAdjuntos: " + archivosAdjuntos;
    }

}