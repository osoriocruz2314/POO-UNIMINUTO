package EjercicioC;

import java.util.Scanner;

public class MainBanco {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ReciboBanco recibo = new ReciboBanco();

        Cuenta cuenta1 = null;
        Cuenta cuenta2 = null;

        int opcion;

        do {
            System.out.println("\nMenú:");
            System.out.println("1. Aperturas de cuentas");
            System.out.println("2. Transferencias");
            System.out.println("3. Cajero automático");
            System.out.println("4. Cierre de mes");
            System.out.println("0. Salir");

            opcion = entrada.nextInt();

            switch(opcion) {

                case 1:

                    entrada.nextLine();

                    System.out.println("Nombres:");
                    String nombres = entrada.nextLine();

                    System.out.println("Apellidos:");
                    String apellidos = entrada.nextLine();

                    System.out.println("Edad:");
                    int edad = entrada.nextInt();
                    entrada.nextLine();

                    String representante = "";

                    if (edad < 18) {
                        System.out.println("Nombre del representante:");
                        representante = entrada.nextLine();
                    }

                    Cliente cliente = new Cliente(nombres, apellidos, edad, representante);

                    System.out.println("Tipo cuenta (1=Ahorros, 2=Corriente):");
                    int tipo = entrada.nextInt();

                    System.out.println("Monto inicial:");
                    double monto = entrada.nextDouble();

                    if (tipo == 1) {
                        cuenta1 = new CuentaAhorros(cliente, monto);
                    } else {
                        if (monto < 200000) {
                            System.out.println("Monto mínimo cuenta corriente: 200000");
                        } else {
                            cuenta1 = new CuentaCorriente(cliente, monto);
                        }
                    }

                    System.out.println("Cuenta creada.");
                    break;

                case 2:

                    if (cuenta1 != null && cuenta2 != null) {

                        System.out.println("Monto transferencia:");
                        double montoT = entrada.nextDouble();

                        recibo.transferencia(cuenta1, cuenta2, montoT);
                        System.out.println("Transferencia realizada.");
                    } else {
                        System.out.println("Debe haber dos cuentas.");
                    }
                    break;

                case 3:

                    if (cuenta1 != null) {

                        System.out.println("Monto retiro:");
                        double retiro = entrada.nextDouble();

                        System.out.println("¿Cajero del banco? (true/false)");
                        boolean esBanco = entrada.nextBoolean();

                        recibo.retiroCajero(cuenta1, retiro, esBanco);
                        System.out.println("Retiro realizado.");
                    }
                    break;

                case 4:

                    if (cuenta1 != null) {

                        recibo.cierreMes(cuenta1);
                        System.out.println("Cierre de mes aplicado.");
                    }
                    break;
            }

        } while (opcion != 0);

        entrada.close();
    }
}
