package ar.edu.tup.tp8.ecommerce;

import java.util.ArrayList;
import java.util.List;

public class Pedido implements Pagable {
    private List<Producto> productos = new ArrayList<>();
    private Cliente cliente;
    private EstadoPedido estado = EstadoPedido.CREADO;

    public Pedido(Cliente cliente){
        this.cliente = cliente;
    }

    public void agregarProducto(Producto p){
        if(p != null) productos.add(p);
    }

    public List<Producto> getProductos(){ return productos; }
    public Cliente getCliente(){ return cliente; }
    public EstadoPedido getEstado(){ return estado; }

    public void setEstado(EstadoPedido nuevo){
        this.estado = nuevo;
        if(cliente != null){
            cliente.notificar("El estado del pedido cambio a: " + nuevo);
        }
    }

    @Override
    public double calcularTotal(){
        double total = 0.0;
        for(Producto p : productos){
            total += p.calcularTotal();
        }
        return total;
    }

    @Override
    public String toString(){
        return "Pedido de " + (cliente != null ? cliente.getNombre() : "Sin cliente") +
               " | items=" + productos.size() + " | estado=" + estado +
               " | total=$" + String.format("%.2f", calcularTotal());
    }
}
