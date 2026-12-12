package com.automail;
import com.automail.models.Correo;
import com.automail.models.CorreoProgramado;
import com.automail.models.Destinatario;
import com.automail.services.GestorCorreos;
import com.automail.services.ServicioEmail;
import com.automail.services.ProgramadorCorreo;
import java.time.LocalDateTime;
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
        GestorCorreos gestor = new GestorCorreos();
        correo.agregarDestinatario(destinatario);
        CorreoProgramado correoP = new CorreoProgramado(correo, LocalDateTime.now().plusSeconds(30));
        ProgramadorCorreo p = new ProgramadorCorreo(gestor, servicio);
        gestor.programarCorreo(correoP);

        System.out.println("======INFORMACION=======");
        System.out.println("Destinatario: " + destinatario.getNombre());
        System.out.println("Asunto: " + correo.getAsunto());
        System.out.println("Hora actual: " + LocalDateTime.now());
        System.out.println("Hora de envio: " + correoP.getFechaEnvio());
        System.out.println("Estado: " + correoP.getEstado());

        System.out.println("Programador iniciando...");
        System.out.println("Esperando la hora de envio...");

        p.iniciar();
    }
}