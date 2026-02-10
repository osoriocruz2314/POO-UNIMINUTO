package EjercicioC;

public class CuentaCorriente extends Cuenta{
    public CuentaCorriente(Cliente cliente, double saldoInicial) {
        super(cliente, saldoInicial, "Corriente");
    }

    public void cobrarMantenimientoMensual() {
        saldo -= saldo * 0.015;
    }

    public void cobrarCheque() {
        saldo -= 3000;
    }

    public void cobrarDeposito(double monto) {

        if (monto < 500000) {
            saldo -= 7000;
        } 
        else if (monto >= 500000 && monto < 2000000) {
            saldo -= (5000 + monto * 0.02);
        } 
        else if (monto >= 2000000 && monto <= 10000000) {
            saldo -= (4000 + monto * 0.02);
        } 
        else {
            saldo -= monto * 0.033;
        }
    }
}
