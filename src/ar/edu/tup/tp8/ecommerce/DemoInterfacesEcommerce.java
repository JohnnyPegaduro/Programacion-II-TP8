package ar.edu.tup.tp8.ecommerce;

public class DemoInterfacesEcommerce {
    public static void run(){
        System.out.println("\n-- Parte 1: Interfaces en e-commerce --");
        Cliente cli = new Cliente("Mati", "mati@example.com");
        Pedido pedido = new Pedido(cli);
        pedido.agregarProducto(new Producto("Mouse", 8000));
        pedido.agregarProducto(new Producto("Teclado", 15000));
        pedido.agregarProducto(new Producto("Auriculares", 12000));

        System.out.println(pedido);

        // Pago con tarjeta con descuento
        TarjetaCredito tc = new TarjetaCredito("Mati", 0.10); // 10% de descuento
        double total = pedido.calcularTotal();
        double conDesc = tc.aplicarDescuento(total);
        System.out.println("Total sin descuento: $" + String.format("%.2f", total));
        System.out.println("Total con descuento (TC): $" + String.format("%.2f", conDesc));
        tc.procesarPago(conDesc);
        pedido.setEstado(EstadoPedido.PAGADO);

        // Notificacion de envio
        pedido.setEstado(EstadoPedido.ENVIADO);

        // Alternativa: pago con PayPal sin descuento
        PayPal pp = new PayPal("cliente@paypal.com");
        pp.procesarPago(1000); // ejemplo
    }
}
