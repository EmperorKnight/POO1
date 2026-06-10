package modelo;

public final class Smartphone extends ProductoElectronico{
    private final int almacenamientoGB;
    private final String SistemaOperativo;

    public Smartphone(double precio, String nombre, String categoria, int mesesGarantias, int almacenamientoGB, String sistemaOperativo) {
        super(precio, nombre, categoria, mesesGarantias);
        this.almacenamientoGB = almacenamientoGB;
        this.SistemaOperativo = sistemaOperativo;
    }

    @Override
    public String obtenerDetallesTecnicos(){
        return "%s | %d GB | %s | Garantia: %d meses"
                .formatted(getNombre(), almacenamientoGB, SistemaOperativo, getMesesGarantias());
    }
}
