package EjercicioC;

public class CuentaAhorros extends Cuenta {
    public CuentaAhorros(Cliente cliente, double saldoInicial) {
        super(cliente, saldoInicial, "Ahorros");
    }

    public void aplicarRendimientoAnual() {
        saldo += saldo * 0.022;
    }

    public void cobrarDeposito(double monto) {

        if (monto >= 500000 && monto < 2000000) {
            saldo -= (3000 + monto * 0.01);
        } 
        else if (monto >= 2000000 && monto <= 10000000) {
            saldo -= (2000 + monto * 0.005);
        } 
        else if (monto > 10000000 && monto < 100000000) {
            saldo -= monto * 0.018;
        } 
        else if (monto >= 100000000) {
            saldo -= monto * 0.02;
        }
    }
}
