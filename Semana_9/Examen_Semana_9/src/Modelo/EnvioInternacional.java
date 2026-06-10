package Modelo;

public class EnvioInternacional extends EnvioGeneral{
    private final String paisDestino;

    public EnvioInternacional(String paisDestino, String codigo, String nombreCliente, double pesoKG, double distancia, Estado estatus) {
        super(codigo,nombreCliente,pesoKG,distancia,estatus);
        this.paisDestino = paisDestino;
    }

    @Override
    public double calculo(){
        double subtotal = 350 + (getPesoKG() * 30);
        double impuesto = subtotal * 0.12;
        double total = subtotal + impuesto;
        if(getPesoKG() > 10){
            total += 250;
        }
        return total;
    }

    @Override
    public void imprimir(){
        System.out.println("Envio Internacional");
        System.out.println("Codigo: "+getCodigo());
        System.out.println("Nombre: "+getNombreCliente());
        System.out.println("Peso: "+getPesoKG()+" Kg");
        System.out.println("Distancia: "+getDistancia()+" Km");
        System.out.println("Estatus: "+getEstado());
        System.out.println("Pais destino: "+paisDestino);
        System.out.println("Total a pagar: C$"+calculo());
    }
}
