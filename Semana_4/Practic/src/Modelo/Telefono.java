package Modelo;

public class Telefono {
    private String numero;
    private double saldo;
    private EstadoTelefono estado;

    public Telefono(String numero, double saldo, EstadoTelefono estado) {
        this.numero = numero;
        this.saldo = saldo;
        this.estado = estado;
    }

    public void llamar(String numero, int minutos){

    }

    public void enviarSMS(String numero, String texto){

    }

    public void recargar(double monto){

    }

    public double consultarSaldo(){

    }

    public String getNumero(){
        return numero;
    }

}
