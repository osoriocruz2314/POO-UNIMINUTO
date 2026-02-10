package EjercicioB;

public class ReciboAlquiler {
    public void generarRecibo(Alquiler alquiler) {

        System.out.println("\n===== RECIBO ALQUILER =====");
        System.out.println("Cliente: " + alquiler.getCliente().getNombre());
        System.out.println("Tipo Barco: " + alquiler.getBarco().getTipoBarco());
        System.out.println("Matricula: " + alquiler.getBarco().getMatricula());
        System.out.println("Eslora: " + alquiler.getBarco().getEslora());
        System.out.println("Año: " + alquiler.getBarco().getAnioFabricacion());
        System.out.println("Posicion amarre: " + alquiler.getAmarre().getPosicion());

        System.out.println("Dias ocupacion: " + alquiler.calcularDias());

        double total = alquiler.calcularCosto();

        System.out.println("TOTAL A PAGAR: $" + total);
    }
}
