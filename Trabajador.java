public class Trabajador {

    private String nombre;
    private CuentaCorriente cuenta;

    public Trabajador(String nombre,
                      CuentaCorriente cuenta) {

        this.nombre = nombre;
        this.cuenta = cuenta;
    }

    public void mostrarDatos() {

        System.out.println("Trabajador: " + nombre);
        System.out.println("Cuenta: " + cuenta.obtenerNumero());
        System.out.println("Saldo: $" + cuenta.consultarSaldo());

    }

}
