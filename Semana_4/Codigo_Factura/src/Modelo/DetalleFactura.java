package Modelo;

public class DetalleFactura {
    private int cantidad;
    private Producto producto;

    public DetalleFactura(int cantidad, Producto producto){
        this.cantidad = cantidad;
        this.producto = producto;
    }

    public Producto getProducto(){
        return producto;
    }

    public int getCantidad(){
        return cantidad;
    }

    public double calcularSubTotal(){
        return cantidad * producto.getPrecio();
    }
}
