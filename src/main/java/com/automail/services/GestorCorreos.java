package com.automail.services;

import com.automail.models.Destinatario;
import com.automail.models.CorreoProgramado;

import java.util.ArrayList;
import java.util.List;

public class GestorCorreos {

    private List<Destinatario> destinatarios;
    private List<CorreoProgramado> correosProgramados;

    public GestorCorreos() {
        destinatarios = new ArrayList<>();
        correosProgramados = new ArrayList<>();
    }

    public void registrarDestinatario(Destinatario destinatario) {
        destinatarios.add(destinatario);
    }

    public Destinatario buscarDestinatario(String email) {

        for (Destinatario destinatario : destinatarios) {

            if (destinatario.getEmail().equalsIgnoreCase(email)) {
                return destinatario;
            }
        }

        return null;
    }

    public boolean eliminarDestinatario(String email) {

        Destinatario destinatario = buscarDestinatario(email);

        if (destinatario != null) {
            destinatarios.remove(destinatario);
            return true;
        }

        return false;
    }

    public void mostrarDestinatarios() {

        for (Destinatario destinatario : destinatarios) {
            System.out.println(destinatario);
        }
    }

    public void programarCorreo(CorreoProgramado correo) {
        correosProgramados.add(correo);
    }

    public List<CorreoProgramado> getCorreosProgramados() {
        return List.copyOf(correosProgramados);
    }
}