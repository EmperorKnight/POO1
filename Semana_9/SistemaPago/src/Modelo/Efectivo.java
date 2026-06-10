package Modelo;

public class Efectivo extends AccionesGenerales{
    private double monto;
    public Efectivo(double cantidadPagar, double monto) {
        super(cantidadPagar);
        this.monto = monto;
    }

    @Override
    public double pagar() {
        double vuelto = 0;
        if(monto > getCantidadPagar()){
            vuelto = monto - getCantidadPagar();
        }
        return vuelto;
    }

    @Override
    public void descripcion() {
        double vuelto = pagar();
        System.out.println("La cantidad a pagar es: C$"+getCantidadPagar());
        System.out.println("La cantidad recibida es: C$" + getMonto());
        System.out.println("Vuelto proporcionado: C$" + vuelto);
    }

    public double getMonto(){
        return monto;
    }
}
