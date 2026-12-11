package com.automail;

import com.automail.models.*;
import com.automail.services.GestorCorreos;

import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        GestorCorreos gestor = new GestorCorreos();

        Destinatario d1 = new Destinatario(
                "Juan Esteban",
                "juan@example.com"
        );

        gestor.registrarDestinatario(d1);

        Correo correo = new Correo(
                "Prueba AutoMail",
                "Hola, este es mi primer correo automático."
        );

        correo.agregarDestinatario(d1);

        CorreoProgramado programado = new CorreoProgramado(
                correo,
                LocalDateTime.now().plusMinutes(5)
        );

        gestor.programarCorreo(programado);

        System.out.println("=== AUTOMAIL ===");

        System.out.println("\nDestinatarios registrados:");
        gestor.mostrarDestinatarios();

        System.out.println("\nInformación del correo:");
        System.out.println(correo);

        System.out.println("\nFecha de envío:");
        System.out.println(programado.getFechaEnvio());

        System.out.println("\nEstado:");
        System.out.println(programado.getEstado());
    }
}