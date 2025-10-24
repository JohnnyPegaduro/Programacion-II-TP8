package ar.edu.tup.tp8.ecommerce;

public class PayPal implements Pago {
    private String emailCuenta;

    public PayPal(String emailCuenta){
        this.emailCuenta = emailCuenta;
    }

    @Override
    public boolean procesarPago(double monto){
        System.out.println("Procesando pago con PayPal (" + emailCuenta + ") por $" + String.format("%.2f", monto));
        return true;
    }
}
