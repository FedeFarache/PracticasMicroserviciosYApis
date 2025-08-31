package Models;

import Interfaces.Contrato;

public class ContratoSueldoPorHora implements Contrato {

    private double horas;
    private double precioHora;

    public ContratoSueldoPorHora(double horas, double precioHora) throws Exception {
        setHoras(horas);
        setPrecioHora(precioHora);
    }

    public double getHoras() {
        return horas;
    }

    public void setHoras(double horas) {
        this.horas = horas;
    }

    public double getPrecioHora() {
        return precioHora;
    }

    public void setPrecioHora(double precioHora) throws Exception{
        if (precioHora <= 0) {
            throw new Exception("El sueldo debe ser mayor a 0");
        }
        this.precioHora = precioHora;
    }

    @Override
    public double calcularSueldo() {
        return horas*precioHora;
    }
}
