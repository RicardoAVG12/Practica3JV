public class Estudiante {

    private String nombre;
    private CuentaAhorro cuenta;

    public Estudiante(String nombre,
                      CuentaAhorro cuenta) {

        this.nombre = nombre;
        this.cuenta = cuenta;
    }

    public void mostrarDatos() {

        System.out.println("Estudiante: " + nombre);
        System.out.println("Cuenta: " + cuenta.obtenerNumero());
        System.out.println("Saldo: $" + cuenta.consultarSaldo());

    }

}
