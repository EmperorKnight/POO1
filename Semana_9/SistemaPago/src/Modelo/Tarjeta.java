package Modelo;

public class Tarjeta extends AccionesGenerales{
    private final String nombre;
    private final String numTarjeta;
    private final String tipoTarjeta;

    public Tarjeta(String nombre, double cantidadPagar, String numTarjeta, String tipoTarjeta) {
        super(cantidadPagar);
        this.nombre = nombre;
        this.numTarjeta = numTarjeta;
        this.tipoTarjeta = tipoTarjeta;
    }

    @Override
    public double pagar() {
        double descuento = cantidadPagar * 0.05;
        double comision = cantidadPagar * 0.02;
        double total;
        if(cantidadPagar > 1000){
            total = cantidadPagar - descuento;
            total += comision;
        }
        else{
            total = cantidadPagar + comision;
        }

        return total;
    }

    @Override
    public void descripcion() {
        double pago = pagar();
        System.out.println("Nombre del cliente " + nombre);
        System.out.println("Ultimos 4 digitos de la tarjeta " + numTarjeta);
        System.out.println("Tipo de tarjeta " + tipoTarjeta);
        System.out.println("Total pagado: C$" + pago);
    }


}
