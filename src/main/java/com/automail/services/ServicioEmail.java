package com.automail.services;

import com.automail.models.Correo;
import com.automail.models.Destinatario;

import jakarta.mail.*;
import jakarta.mail.internet.*;

import java.io.IOException;
import java.util.Properties;

public class ServicioEmail {

    private final String email;
    private final String password;

    private final String servidor = "smtp.gmail.com";
    private final int puerto = 587;

    // Constructor
    public ServicioEmail(String email, String password) {

        if (email == null || email.isBlank()
                || password == null || password.isBlank()) {

            throw new IllegalArgumentException(
                    "Credenciales no configuradas"
            );
        }

        this.email = email;
        this.password = password;
    }

    // Configuración del servidor SMTP
    private Properties configurarSMTP() {

        Properties propiedades = new Properties();

        propiedades.put("mail.smtp.host", servidor);
        propiedades.put("mail.smtp.port", puerto);
        propiedades.put("mail.smtp.auth", "true");
        propiedades.put("mail.smtp.starttls.enable", "true");
        propiedades.put("mail.smtp.starttls.required", "true");
        propiedades.put("mail.smtp.ssl.checkserveridentity", "true");

        propiedades.put("mail.smtp.connectiontimeout", "10000");
        propiedades.put("mail.smtp.timeout", "10000");
        propiedades.put("mail.smtp.writetimeout", "10000");

        return propiedades;
    }

    // Crear sesión autenticada
    private Session crearSesion() {

        return Session.getInstance(
                configurarSMTP(),
                new Authenticator() {

                    @Override
                    protected PasswordAuthentication
                    getPasswordAuthentication() {

                        return new PasswordAuthentication(
                                email, password
                        );
                    }
                }
        );
    }

    // Enviar correo electrónico
    public boolean enviarCorreo(Correo correo) {

        if (correo == null || !correo.esValido()) {

            System.out.println("El correo no es válido.");
            return false;
        }

        try {

            Session sesion = crearSesion();

            MimeMessage mensaje = new MimeMessage(sesion);

            // Remitente
            mensaje.setFrom(new InternetAddress(email));

            // Destinatarios
            for (Destinatario destinatario
                    : correo.getDestinatarios()) {

                mensaje.addRecipient(
                        Message.RecipientType.TO,
                        new InternetAddress(
                                destinatario.getEmail(), true
                        )
                );
            }

            // Asunto
            mensaje.setSubject(correo.getAsunto(), "UTF-8");

            // Contenido del correo
            MimeMultipart contenido = new MimeMultipart();

            MimeBodyPart texto = new MimeBodyPart();
            texto.setText(correo.getMensaje(), "UTF-8");

            contenido.addBodyPart(texto);

            // Archivos adjuntos
            for (String ruta : correo.getArchivosAdjuntos()) {

                MimeBodyPart archivo = new MimeBodyPart();
                archivo.attachFile(ruta);

                contenido.addBodyPart(archivo);
            }

            mensaje.setContent(contenido);

            // Enviar mensaje
            Transport.send(mensaje);

            System.out.println("Correo enviado correctamente.");

            return true;

        } catch (MessagingException | IOException e) {

            System.out.println(
                    "Error al enviar el correo: "
                            + e.getMessage()
            );

            return false;
        }
    }
}