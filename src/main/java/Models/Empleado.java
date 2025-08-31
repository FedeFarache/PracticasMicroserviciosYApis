package Models;

import Interfaces.Contrato;

public class Empleado {
    private String nombre;
    private String apellido;
    private int edad;
    private Contrato contrato;


    public Empleado(String nombre, String apellido, int edad, Contrato contrato) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.contrato = contrato;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Contrato getContrato() {
        return contrato;
    }

    public void setContrato(Contrato contrato) {
        this.contrato = contrato;
    }
}


