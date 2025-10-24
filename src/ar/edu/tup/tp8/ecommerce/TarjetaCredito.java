package ar.edu.tup.tp8.ecommerce;

public class TarjetaCredito implements Pago, PagoConDescuento {
    private String titular;
    private double porcentajeDescuento; // ej: 0.10 = 10%

    public TarjetaCredito(String titular, double porcentajeDescuento){
        this.titular = titular;
        this.porcentajeDescuento = porcentajeDescuento;
    }

    @Override
    public double aplicarDescuento(double monto){
        return monto * (1.0 - porcentajeDescuento);
    }

    @Override
    public boolean procesarPago(double monto){
        System.out.println("Procesando pago con Tarjeta de " + titular + " por $" + String.format("%.2f", monto));
        return true;
    }
}
