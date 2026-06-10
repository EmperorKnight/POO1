package modelo;

public sealed interface DispositivoElectronico permits ProductoElectronico{
    String getNombre();
    double getPrecio();
    String getCategoria();
    int getMesesGarantias();
}
