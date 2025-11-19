public class cuentaBancaria {

    private String numeroCuenta;
    private String titular;
    private double saldo;


    public cuentaBancaria(String numeroCuenta, String titular, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Depósito exitoso. Nuevo saldo: " + this.saldo);
        } else {
            System.out.println("El monto debe ser mayor a cero.");
        }
    }

    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("El monto debe ser mayor a cero.");
        } else if (monto > this.saldo) {
            System.out.println("Fondos insuficientes.");
        } else {
            this.saldo -= monto;
            System.out.println("Retiro exitoso. Nuevo saldo: " + this.saldo);
        }
    }

    
    public void mostrarDatos() {
        System.out.println("---- DATOS DE LA CUENTA ----");
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo);
        System.out.println("-----------------------------");
    }
}
