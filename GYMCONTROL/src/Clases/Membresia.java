package Clases;

import java.time.LocalDate;

public class Membresia {

    private String tipo;
    private double precio;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;

    public Membresia(String tipo, double precio) {
        this.tipo = tipo;
        this.precio = precio;

        fechaInicio = LocalDate.now();

        switch (tipo) {
            case "Mensual":
                fechaFin = fechaInicio.plusMonths(1);
                break;
            case "Trimestral":
                fechaFin = fechaInicio.plusMonths(3);
                break;
            case "Anual":
                fechaFin = fechaInicio.plusYears(1);
                break;
        }
    }

    public boolean estaVencida() {
        return LocalDate.now().isAfter(fechaFin);
    }

    public String getTipo() {
        return tipo;
    }

    public double getPrecio() {
        return precio;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }
}