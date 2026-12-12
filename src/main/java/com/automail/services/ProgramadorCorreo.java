package com.automail.services;
import com.automail.models.CorreoProgramado;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;


public class ProgramadorCorreo {

    private final GestorCorreos gestorCorreos;
    private final ServicioEmail servicioEmail;
    private final ScheduledExecutorService gestionTarea;
    public ProgramadorCorreo(GestorCorreos gestorCorreos, ServicioEmail servicioEmail){
        this.gestorCorreos=gestorCorreos;
        this.servicioEmail=servicioEmail;
        this.gestionTarea=Executors.newSingleThreadScheduledExecutor();

    }

    public void revisarCorreos() {
        for (CorreoProgramado e : gestorCorreos.getCorreosProgramados()) {
            if (e.listoParaEnviar()) {
                boolean Estado = servicioEmail.enviarCorreo(e.getCorreo());

                if (Estado) {
                    e.marcarEnviado();
                } else {
                    e.marcarFallido();
                }
            }
        }

    }
    public void iniciar(){
        gestionTarea.scheduleWithFixedDelay(
                this::revisarCorreos,
                0,
                1,
               TimeUnit.SECONDS
        );
    }
    public void detener(){
        gestionTarea.shutdown();
    }
}
