package ni.cafe.corporativa.modelo;

public class ProductorCafe {
    private String nombre;
    private String comunidad;

    public ProductorCafe(String nombre, String comunidad){
        this.nombre = nombre;
        this.comunidad = comunidad;
    }

    // PASO DE MENSAJE
    // entregaLote es un mensaje que este objeto envia
    public LoteCafe entregarLote(double kg){
        System.out.println(nombre + "("+comunidad+") prepara lote de " +
                kg + " kg");

        return new LoteCafe(comunidad, kg, "Caturna", "1200");
    }

    public String getNombre(){
        return nombre;
    }
}