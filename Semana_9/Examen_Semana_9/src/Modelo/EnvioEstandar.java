package Modelo;

public class EnvioEstandar extends EnvioGeneral{
    private final Estado prioridad;

    public EnvioEstandar(Estado prioridad, String codigo, String nombreCliente, double pesoKG, double distancia, Estado estado){
        super(codigo,nombreCliente,pesoKG,distancia,estado);
        this.prioridad = prioridad;
    }

    @Override
    public double calculo(){
        double total = 50 + (getPesoKG() * 10) + (getDistancia() * 0.50);
        if(prioridad == Estado.EXPRESS) {
            total += 120;
        }
        return total;
    }

    @Override
    public void imprimir(){
        System.out.println("Envio Estandar");
        System.out.println("Codigo: "+getCodigo());
        System.out.println("Nombre: "+getNombreCliente());
        System.out.println("Peso: "+getPesoKG()+" Kg");
        System.out.println("Distancia: "+getDistancia()+" Km");
        System.out.println("Estatus: "+getEstado());
        System.out.println("Prioridad: "+ prioridad);
        System.out.println("Total a pagar: C$"+calculo());
    }
}
