package com.Pprueba.Prueb.DTO;

public class PacienteDto {
    private String nombre_completo;
    private String dni;

    public PacienteDto(String nombre, String apellido,  String dni) {
        this.nombre_completo = apellido + ", " + nombre;
        this.dni = dni;
    }

    public String getNombre_completo() {
        return nombre_completo;
    }

    public void setNombre_completo(String nombre_completo) {
        this.nombre_completo = nombre_completo;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }


}
