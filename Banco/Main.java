public class Main {
    public static void main(String[] args) {

        // Crear una cuenta
        cuentaBancaria cuenta1 = new cuentaBancaria("12345", "Juan Camilo", 1000);

        cuenta1.mostrarDatos();

        cuenta1.depositar(500);

        cuenta1.retirar(2000);

        cuenta1.retirar(300);

        cuenta1.mostrarDatos();
    }
}
