package EjercicioB;

public class AlquilerCorto extends Alquiler{
    @Override
    public double calcularCosto() {
        long dias = calcularDias();
        return dias * 25000;
    }
}
