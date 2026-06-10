package Modelo;

public class Facturacion {
    public static void main(String[] args) {
        //Crear cliente
        Cliente cliente = new Cliente("C001", "Ana López", "ana@gmail.com");

        //Crear producto
        Producto producto1 = new Producto("P001", "Teclado", 25.50);
        Producto producto2 = new Producto("P002", "Mouse", 15.75);

        //Crear detalles factura
        DetalleFactura detalle1 = new DetalleFactura(2,producto1);
        DetalleFactura detalle2 = new DetalleFactura(3,producto2);

        //Crear Factura
        Factura factura = new Factura(1001, "2026-04-08", cliente);

        //Agregar detalles
        factura.agregarDetalle(detalle1);
        factura.agregarDetalle(detalle2);

        //Imprimir factura
        factura.imprimirFactura();
    }
}
