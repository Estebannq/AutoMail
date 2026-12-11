package com.automail;

import com.automail.models.Correo;
import com.automail.models.Destinatario;
import com.automail.services.ServicioEmail;

public class Main {

    public static void main(String[] args) {

        String email = System.getenv("EMAIL_USUARIO");
        String password = System.getenv("EMAIL_PASSWORD");

        ServicioEmail servicio = new ServicioEmail(
                email, password
        );

        Destinatario destinatario = new Destinatario(
                "Juan Esteban", email
        );

        Correo correo = new Correo(
                "Prueba de AutoMail",
                "Hola, este es mi primer correo enviado desde Java."
        );

        correo.agregarDestinatario(destinatario);

        servicio.enviarCorreo(correo);
    }
}