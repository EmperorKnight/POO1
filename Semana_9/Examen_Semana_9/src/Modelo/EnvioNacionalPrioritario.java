package Modelo;

public class EnvioNacionalPrioritario extends EnvioGeneral{
    private final Estado estado;
    private final double valorDeclarado;

    public EnvioNacionalPrioritario(Estado estado, double valorDeclarado, String codigo, String nombreCliente, double pesoKG, double distancia, Estado estatus) {
        super(codigo, nombreCliente, pesoKG, distancia, estatus);
        this.estado = estado;
        this.valorDeclarado = valorDeclarado;
    }

    @Override
    public double calculo(){
        double subtotal = 120 + (getPesoKG() * 10);
        double seguro = valorDeclarado * 0.03;
        double total = subtotal + seguro;
        if(estado == Estado.FRAGIL){
            total += 80;
        }
        return total;
    }

    @Override
    public void imprimir(){
        System.out.println("Envio Nacional Prioritario");
        System.out.println("Codigo: "+getCodigo());
        System.out.println("Nombre: "+getNombreCliente());
        System.out.println("Peso: "+getPesoKG()+" Kg");
        System.out.println("Distancia: "+getDistancia()+" Km");
        System.out.println("Estatus: "+getEstado());
        System.out.println("Estado: "+ estado);
        System.out.println("Valor declarado del producto: "+valorDeclarado);
        System.out.println("Total a pagar: C$"+calculo());
    }
}
