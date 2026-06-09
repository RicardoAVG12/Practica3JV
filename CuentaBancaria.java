public abstract class CuentaBancaria implements Transaccionable {

    protected double saldo;
    protected String numeroCuenta;

    public CuentaBancaria(String numeroCuenta, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    @Override
    public void depositar(double monto) {

        if (monto > 0) {
            saldo += monto;
            System.out.println("Deposito realizado: $" + monto);
        }

    }

    @Override
    public void retirar(double monto) {

        if (monto <= saldo) {
            saldo -= monto;
            System.out.println("Retiro realizado: $" + monto);
        } else {
            System.out.println("Fondos insuficientes.");
        }

    }

    public double consultarSaldo() {
        return saldo;
    }

    public String obtenerNumero() {
        return numeroCuenta;
    }

}
