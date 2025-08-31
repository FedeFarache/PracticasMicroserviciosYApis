package Models;

import Interfaces.Contrato;

import java.util.List;


public class EmpleadoAdministrativo extends Empleado{

    public EmpleadoAdministrativo(String nombre, String apellido, int edad, Contrato contrato) {
        super(nombre, apellido, edad, contrato);
    }

    public void crearEmpleadoSueldoFijo(String nombre,String apellido, int edad, double sueldo, Empresa empresa) throws Exception {

         ContratoSueldoFijo contrato = new ContratoSueldoFijo(sueldo);
         EmpleadoBasico empleado = new EmpleadoBasico(nombre, apellido,edad, contrato);
         empresa.addEmpleado(empleado);


    }
    public void crearEmpleadoSueldoPorHora(String nombre,String apellido, int edad, double horas, double precioHora, Empresa empresa) throws Exception {
        ContratoSueldoPorHora contrato = new ContratoSueldoPorHora(horas,precioHora);
        EmpleadoBasico empleado = new EmpleadoBasico(nombre, apellido,edad, contrato);
        empresa.addEmpleado(empleado);

    }
    public void determinarSalarios(Empresa empresa){
        List<Empleado> empleados = empresa.getEmpleados();
        double acumuladorDeSueldos = 0;

        for (Empleado e: empleados){
            acumuladorDeSueldos += e.getContrato().calcularSueldo();
        }

        System.out.println("El salario total a pagar es $" + acumuladorDeSueldos);

    }
}
