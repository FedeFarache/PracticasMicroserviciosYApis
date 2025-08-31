package Models;

import Interfaces.Contrato;

public class EmpleadoBasico extends Empleado{

    public EmpleadoBasico(String nombre, String apellido, int edad, Contrato contrato) {
        super(nombre, apellido, edad, contrato);
    }


    @Override
    public String toString() {
        return "EmpleadoBasico{}";
    }
}
