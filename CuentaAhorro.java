public class CuentaAhorro extends CuentaBancaria {

    private double montoLimite;
    private double tasa;

    public CuentaAhorro(String numeroCuenta,
                        double saldo,
                        double montoLimite,
                        double tasa) {

        super(numeroCuenta, saldo);
        this.montoLimite = montoLimite;
        this.tasa = tasa;
    }

    @Override
    public void retirar(double monto) {

        if (monto > montoLimite) {
            System.out.println("El monto excede el limite permitido.");
        }
        else if (monto <= saldo) {
            saldo -= monto;
            System.out.println("Retiro realizado: $" + monto);
        }
        else {
            System.out.println("Fondos insuficientes.");
        }

    }

    public double calcularIntereses() {

        return saldo * tasa;

    }

}
