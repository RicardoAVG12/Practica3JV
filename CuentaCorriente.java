public class CuentaCorriente extends CuentaBancaria {

    private double comision;

    public CuentaCorriente(String numeroCuenta,
                           double saldo,
                           double comision) {

        super(numeroCuenta, saldo);
        this.comision = comision;
    }

    public void girarCheque(double monto) {

        if (monto <= saldo) {
            saldo -= monto;
            System.out.println("Cheque girado por $" + monto);
        } else {
            System.out.println("No hay saldo suficiente para girar el cheque.");
        }

    }

    public void cobrarComision() {

        if (saldo >= comision) {
            saldo -= comision;
            System.out.println("Comision cobrada: $" + comision);
        } else {
            System.out.println("Saldo insuficiente para cobrar comision.");
        }

    }

}
