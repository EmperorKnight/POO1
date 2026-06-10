package modelo;

public abstract sealed class ProductoElectronico implements DispositivoElectronico permits Smartphone{
    private String nombre;
    private double precio;
    private String categoria;
    private int mesesGarantias;

    public ProductoElectronico(double precio, String nombre, String categoria, int mesesGarantias) {
        this.precio = precio;
        this.nombre = nombre;
        this.categoria = categoria;
        this.mesesGarantias = mesesGarantias;
    }

    @Override public String getNombre(){return this.nombre;}
    @Override public double getPrecio(){return this.precio;}
    @Override public String getCategoria(){return this.categoria;}
    @Override public int getMesesGarantias(){return this.mesesGarantias;}

    public abstract String obtenerDetallesTecnicos();

    @Override
    public String toString(){
        return "%s [%.2f$]".formatted(this.nombre, this.precio);
    }
}
