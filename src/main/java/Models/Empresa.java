package Models;

import java.time.LocalDate ;
import java.util.ArrayList;
import java.util.List;

public class Empresa {
    private String nombre;
    private LocalDate fechaInicio;
    private String rubro;
    private List<Empleado> empleados;

    public Empresa(String nombre, LocalDate fechaInicio, String rubro) {
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.rubro = rubro;
        this.empleados = new ArrayList<>();
    }

    public Empresa(String nombre, LocalDate fechaInicio) {
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getRubro() {
        return rubro;
    }

    public void setRubro(String rubro) {
        this.rubro = rubro;
    }

    public List<Empleado> getEmpleados() {
        return empleados;
    }

    public void addEmpleado(Empleado empleado){
        this.empleados.add(empleado);
    }



    @Override
    public String toString() {
        return "Empresa{" +
                "nombre='" + nombre + '\'' +
                ", fechaInicio=" + fechaInicio +
                ", rubro='" + rubro + '\'' +
                '}';
    }
}


