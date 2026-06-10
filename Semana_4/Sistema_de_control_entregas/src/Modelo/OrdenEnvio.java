package Modelo;

import java.util.ArrayList;
import java.util.List;

public class OrdenEnvio {
    private String numeroOrden;
    private Cliente cliente;
    private List<DetalleEnvio> detalles;

    public OrdenEnvio(String numeroOrden, Cliente cliente){
        this.numeroOrden = numeroOrden;
        this.cliente = cliente;
        this.detalles = new ArrayList<>();
    }

    public String getNumeroOrden(){
        return numeroOrden;
    }

    public Cliente getCliente(){
        return cliente;
    }

    public List<DetalleEnvio> getDetalles(){
        return detalles;
    }

    public void setCliente(Cliente cliente){
        this.cliente = cliente;
    }

    public void agregarDetalle(DetalleEnvio detalle){
        detalles.add(detalle);
    }

    public double calcularTotal(){
        double total = 0;
        if(!detalles.isEmpty()) {
            for (DetalleEnvio de : detalles) {
                total += de.calcularSubTotal();
            }
        }
        return total;
    }

    public void mostrarDetalle(){
        double total = calcularTotal();
        int num = 1;
        System.out.println("====================================");
        System.out.println("Detalles del envío:");
        System.out.println("\nNombre del cliente: " + cliente.getNombre());
        System.out.println("ID del cliente: " + cliente.getId());
        System.out.println("Telefono del cliente: " + cliente.getTelefono());
        for (DetalleEnvio de : detalles){
           System.out.println("\nDescripción del paquete #"+ num + ": " + de.getPaquete().getDescripcion());
           System.out.println("Peso del paquete por Kilo: " + de.getPaquete().getPesoKG() + " kg");
           System.out.println("Costo por kilo del paquete: C$" + de.getPaquete().getCostoPorKilo());
           System.out.println("Subtotal el paquete: C$" + de.calcularSubTotal());
           num += 1;
        }
        System.out.println("\nTotal de la orden: C$" + total);
    }

}
