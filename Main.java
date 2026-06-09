public class Main {

    public static void main(String[] args) {

        CuentaCorriente cc =
                new CuentaCorriente(
                        "CC001",
                        5000,
                        50
                );

        cc.depositar(1000);
        cc.retirar(500);
        cc.girarCheque(1000);
        cc.cobrarComision();

        System.out.println("Saldo Cuenta Corriente: "
                + cc.consultarSaldo());

        System.out.println();

        CuentaAhorro ca =
                new CuentaAhorro(
                        "CA001",
                        10000,
                        3000,
                        0.05
                );

        ca.depositar(2000);
        ca.retirar(2500);

        System.out.println("Intereses: $"
                + ca.calcularIntereses());

        System.out.println();

        Trabajador trabajador =
                new Trabajador("Ricardo", cc);

        Estudiante estudiante =
                new Estudiante("Fernando", ca);

        trabajador.mostrarDatos();

        System.out.println();

        estudiante.mostrarDatos();

    }

}
