package Models;

import Interfaces.Contrato;

public class ContratoSueldoFijo implements Contrato  {

    public ContratoSueldoFijo(double sueldo) throws Exception {
       setSueldo(sueldo);
    }

    private double sueldo;

    public void setSueldo(double sueldo) throws Exception {
        if (sueldo <= 0) {
            throw new Exception("El sueldo debe ser mayor a 0");
        }
        this.sueldo = sueldo;
    }

    @Override
    public double calcularSueldo() {
        return sueldo;
    }
}
