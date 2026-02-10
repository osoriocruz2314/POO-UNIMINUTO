package EjercicioC;

public class Banco {
    public void transferir(Cuenta origen, Cuenta destino, double monto) {

        origen.retirar(monto);
        destino.depositar(monto);

        System.out.println("Transferencia realizada correctamente.");
    }

    public void retiroCajero(Cuenta cuenta, double monto, boolean esDelBanco) {

        cuenta.retirar(monto);

        if (!esDelBanco) {
            cuenta.retirar(4500);
        }

        System.out.println("Retiro realizado en cajero.");
    }

    public void cierreMes(Cuenta cuenta) {

        if (cuenta instanceof CuentaCorriente) {
            ((CuentaCorriente) cuenta).cobrarMantenimientoMensual();
        }

        if (cuenta instanceof CuentaAhorros) {
            ((CuentaAhorros) cuenta).aplicarRendimientoAnual();
        }

        System.out.println("Cierre de mes aplicado.");
    }
}
