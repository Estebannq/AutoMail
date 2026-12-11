
package com.automail.models;

public class Destinatario{
    private String nombre;
    private String email;

    public Destinatario(String nombre, String email) {
        this.nombre = nombre;
        setEmail(email);
    }
    public String getNombre(){
        return nombre;
    }
    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        if(email == null || !email.contains("@")){
            throw new IllegalArgumentException("Correo electronico invalido");
        }
        this.email = email;
    }

    @Override
    public String toString(){
        return nombre + " <" + email + ">";
    }
}