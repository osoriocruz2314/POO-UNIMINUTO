package EjercicioB;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class Alquiler {
    protected Cliente cliente;
    protected Barco barco;
    protected Amarre amarre;
    protected LocalDate fechaInicio;
    protected LocalDate fechaFin;

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Barco getBarco() {
        return barco;
    }

    public void setBarco(Barco barco) {
        this.barco = barco;
    }

    public Amarre getAmarre() {
        return amarre;
    }

    public void setAmarre(Amarre amarre) {
        this.amarre = amarre;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public long calcularDias() {
        return ChronoUnit.DAYS.between(fechaInicio, fechaFin);
    }

    public abstract double calcularCosto();
}
