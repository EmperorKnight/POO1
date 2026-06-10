package Modelo;

public class Libro extends Materiales{
    private String autor;
    private int numeroPaginas;

    public Libro(String titulo, String autor, int numeroPaginas, int anio, String codigo){
        super(titulo, anio, codigo);
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public double aplicarMulta(int diasRetraso){
        return diasRetraso * 5;
    }

    @Override
    public void prestar(String titulo){
        setDisponibilidad(false);
        System.out.println("Libro '" + titulo + "' prestado");
        System.out.println("Devolver dentro de 15 dias");
    }

    @Override
    public void devolver(String titulo){
        setDisponibilidad(true);
        System.out.println("Libro '" + titulo + "' devuelto");
    }

}
