package EjercicioC;

public class ReciboBanco {
    public void procesarDeposito(Cuenta cuenta, double monto) {

        cuenta.depositar(monto);

        if (cuenta instanceof CuentaCorriente) {

            if (monto < 500000) {
                cuenta.setSaldo(cuenta.getSaldo() - 7000);
            } 
            else if (monto >= 500000 && monto < 2000000) {
                cuenta.setSaldo(cuenta.getSaldo() - (5000 + monto * 0.02));
            } 
            else if (monto >= 2000000 && monto <= 10000000) {
                cuenta.setSaldo(cuenta.getSaldo() - (4000 + monto * 0.02));
            } 
            else {
                cuenta.setSaldo(cuenta.getSaldo() - monto * 0.033);
            }
        }

        if (cuenta instanceof CuentaAhorros) {

            if (monto >= 500000 && monto < 2000000) {
                cuenta.setSaldo(cuenta.getSaldo() - (3000 + monto * 0.01));
            } 
            else if (monto >= 2000000 && monto <= 10000000) {
                cuenta.setSaldo(cuenta.getSaldo() - (2000 + monto * 0.005));
            } 
            else if (monto > 10000000 && monto < 100000000) {
                cuenta.setSaldo(cuenta.getSaldo() - monto * 0.018);
            } 
            else if (monto >= 100000000) {
                cuenta.setSaldo(cuenta.getSaldo() - monto * 0.02);
            }
        }
    }

    public void generarCheque(CuentaCorriente cuenta) {
        cuenta.setSaldo(cuenta.getSaldo() - 3000);
    }

    public void cobrarMantenimiento(CuentaCorriente cuenta) {
        cuenta.setSaldo(cuenta.getSaldo() - (cuenta.getSaldo() * 0.015));
    }

    public void aplicarRendimiento(CuentaAhorros cuenta) {
        cuenta.setSaldo(cuenta.getSaldo() + (cuenta.getSaldo() * 0.022));
    }

    public void retiroCajero(Cuenta cuenta, double monto, boolean esDelBanco) {

        cuenta.retirar(monto);

        if (!esDelBanco) {
            cuenta.setSaldo(cuenta.getSaldo() - 4500);
        }
    }

    public void transferencia(Cuenta origen, Cuenta destino, double monto) {

        origen.retirar(monto);
        destino.depositar(monto);
    }

    public void cierreMes(Cuenta cuenta) {

        if(cuenta instanceof CuentaCorriente) {
            cobrarMantenimiento((CuentaCorriente) cuenta);
        }

        if(cuenta instanceof CuentaAhorros) {
            aplicarRendimiento((CuentaAhorros) cuenta);
        }
    }
}
