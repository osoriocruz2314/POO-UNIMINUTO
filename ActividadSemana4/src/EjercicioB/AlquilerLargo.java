package EjercicioB;

public class AlquilerLargo extends Alquiler{
    @Override
    public double calcularCosto() {
        long dias = calcularDias();
        double base = dias * 25000;
        return base + (base * 0.10);
    }
}
