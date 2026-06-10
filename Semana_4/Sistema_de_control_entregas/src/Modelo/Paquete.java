package Modelo;

public class Paquete {
    private String descripcion;
    private double pesoKG;
    private double costoPorKilo;

    public Paquete(String descripcion, double pesoKG, double costoPorKilo) {
        this.descripcion = descripcion;
        this.pesoKG = pesoKG;
        this.costoPorKilo = costoPorKilo;
    }

    public String getDescripcion(){
        return descripcion;
    }

    public double getPesoKG(){
        return pesoKG;
    }

    public double getCostoPorKilo(){
        return costoPorKilo;
    }

    public void setDescripcion(String descripcion){
        this.descripcion = descripcion;
    }

    public void setPesoKG(double pesoKG){
        this.pesoKG = pesoKG;
    }

    public void setCostoPorKilo(double costoPorKilo){
        this.costoPorKilo = costoPorKilo;
    }

}
