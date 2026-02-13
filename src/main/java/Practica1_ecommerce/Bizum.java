package Practica1_ecommerce;

import redes_sociales.Basico;

import java.util.Random;
import java.util.Scanner;

public class Bizum extends Metodo_pago {

    private static Random ran= new Random();
    private String telefono;
    private int pin;


    public Bizum(String telefono, int pin){

        this.telefono=telefono;
        this.pin=ran.nextInt(99999,1000000);

    }
    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getPin() {
        return pin;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

    @Override
    public String toString() {
        return "Bizum{" +
                "telefono='" + telefono + '\'' +
                ", pin=" + pin +
                '}';
    }


public void validadBizum(String telefono, int pin ){

    if (telefono.length()==9){}

    this.telefono=telefono;

    System.out.println(pin);

}


    @Override
    public void procesarPago(double importe) {
        System.out.println("Procesando pago de"+importe+" € con Bizum");
    }
}
