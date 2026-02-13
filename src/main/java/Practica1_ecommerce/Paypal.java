package Practica1_ecommerce;

public class Paypal extends Metodo_pago {
    private String cuenta;
    private double saldo;

    public Paypal(String cuenta){

        this.cuenta=cuenta;
        this.saldo=23;

    }

    public String getCuenta() {
        return cuenta;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void validarPaypal(String cuenta) {

        if (cuenta.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.com$")) {
            System.out.println("Correo válido");

    } else {
            System.out.println("Correo inválido");
        }

    }

    @Override
    public String toString() {
        return "Paypal{" +
                "cuenta='" + cuenta + '\'' +
                ", saldo=" + saldo +
                '}';
    }

    @Override
    public void procesarPago(double importe) {
        if (importe<=saldo) {
            System.out.println("Procesando pago de " + importe + " € con PayPal");
        }else{

            System.out.println("EL saldo es insuficiente");
        }
    }
}
