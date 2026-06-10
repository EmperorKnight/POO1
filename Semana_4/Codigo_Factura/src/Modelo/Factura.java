package Modelo;

import java.util.ArrayList;
import java.util.List;

public class Factura {
    private int numero;
    private String fecha;
    private Cliente cliente;
    private List<DetalleFactura> detalles;

    public Factura(int numero, String fecha, Cliente cliente){
        this.numero = numero;
        this.fecha = fecha;
        this.cliente = cliente;
        this.detalles = new ArrayList<>();
    }

    public void agregarDetalle(DetalleFactura detalle){
        detalles.add(detalle);
    }

    public double calcularTotal(){
        double total = 0;
        for(DetalleFactura detalle : detalles){
            total += detalle.calcularSubTotal();
        }
        return total;
    }

    public void imprimirFactura(){
        System.out.println("============================");
        System.out.println("FACTURA Numero: " + numero);
        System.out.println("FECHA: " + fecha);
        System.out.println("CLIENTE: " + cliente.getNombre());
        System.out.println("============================");
        System.out.println("DETALLES: ");
        for (DetalleFactura detalle : detalles){
            Producto producto = detalle.getProducto();

            System.out.println(
                    "Producto: " + producto.getDescripcion() +
                    "|Cantidad: " + detalle.getCantidad() +
                    "|Precio: " + producto.getPrecio() +
                    "|Subtotal: " + detalle.calcularSubTotal()
            );
        }

        System.out.println("=============================");
        System.out.println("Total: " + calcularTotal());
        System.out.println("=============================");
    }
}
