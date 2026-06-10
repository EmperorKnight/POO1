package Modelo;

public abstract class Materiales {
    private String codigo;
    private String titulo;
    private int aPublicacion;
    private boolean disponibilidad;

    public Materiales (String titulo, int aPublicacion, String codigo) {
        this.titulo = titulo;
        this.aPublicacion = aPublicacion;
        this.codigo = codigo;
        this.disponibilidad = true;
    }

    public abstract double aplicarMulta(int diasRetraso);
    public abstract void prestar(String titulo);
    public abstract void devolver(String titulo);

    public void setDisponibilidad(boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    public boolean isDisponibilidad() {
        return disponibilidad;
    }
}
