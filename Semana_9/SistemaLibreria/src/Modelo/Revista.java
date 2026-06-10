package Modelo;

public class Revista extends Materiales{
    private int numeroEdicion;
    private String mesPublicacion;

    public Revista(String titulo, int anio, String codigo, int numeroEdicion, String mesPublicacion) {
        super(titulo, anio, codigo);
        this.numeroEdicion = numeroEdicion;
        this.mesPublicacion = mesPublicacion;
    }

    @Override
    public double aplicarMulta(int diasRetraso) {
        return diasRetraso * 3;
    }

    @Override
    public void prestar(String titulo){
        setDisponibilidad(false);
        System.out.println("Revista '" + titulo + "' prestado");
        System.out.println("Devolver dentro de 7 dias");
    }

    @Override
    public void devolver(String titulo){
        setDisponibilidad(true);
        System.out.println("Revista '" + titulo + "' devuelto");
    }
}
