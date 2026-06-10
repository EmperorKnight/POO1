package Modelo;

public class DetalleEnvio {
    private Paquete paquete;

    public DetalleEnvio(Paquete paquete){
        this.paquete = paquete;
    }

    public Paquete getPaquete(){
        return paquete;
    }

    public void setPaquete(Paquete paquete){
        this.paquete = paquete;
    }

    public double calcularSubTotal(){
        double subtotal = 0;

        subtotal = paquete.getPesoKG() * paquete.getCostoPorKilo();

        return subtotal;
    }
}
