package EjercicioB;

import java.time.LocalDate;
import java.util.Scanner;

public class MainPuerto {
    public static void main(String[] args) {
         Scanner entrada = new Scanner(System.in);

        Cliente cliente = new Cliente();

        System.out.print("Nombre cliente: ");
        cliente.setNombre(entrada.nextLine());

        Barco barco;

        System.out.println("Tipo de barco:");
        System.out.println("1. Velero");
        System.out.println("2. Yate");
        System.out.println("3. Deportivo");

        int tipoBarco = entrada.nextInt();
        entrada.nextLine();

        if (tipoBarco == 1) barco = new Velero();
        else if (tipoBarco == 2) barco = new Yate();
        else barco = new Deportivo();

        System.out.print("Matricula: ");
        barco.setMatricula(entrada.nextLine());

        System.out.print("Eslora: ");
        barco.setEslora(entrada.nextDouble());

        System.out.print("Año fabricacion: ");
        barco.setAnioFabricacion(entrada.nextInt());

        Amarre amarre = new Amarre();
        System.out.print("Posicion amarre: ");
        System.out.println("1. Parelelo");
        System.out.println("2. Popa");
        System.out.println("3. Báltico");
        amarre.setPosicion(entrada.nextInt());

        Alquiler alquiler;

        System.out.println("Tipo alquiler:");
        System.out.println("1. Corto");
        System.out.println("2. Largo");

        int tipoAlquiler = entrada.nextInt();

        if (tipoAlquiler == 1) alquiler = new AlquilerCorto();
        else alquiler = new AlquilerLargo();

        alquiler.setCliente(cliente);
        alquiler.setBarco(barco);
        alquiler.setAmarre(amarre);

        System.out.print("Fecha inicio (AAAA-MM-DD): ");
        alquiler.setFechaInicio(LocalDate.parse(entrada.next()));

        System.out.print("Fecha fin (AAAA-MM-DD): ");
        alquiler.setFechaFin(LocalDate.parse(entrada.next()));

        ReciboAlquiler recibo = new ReciboAlquiler();
        recibo.generarRecibo(alquiler);

        entrada.close();
    }
}
