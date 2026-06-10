package Servicio;

import dto.ResumenCategoria;
import modelo.DispositivoElectronico;
import modelo.ProductoElectronico;

import java.util.List;
import java.util.stream.Collectors;

public class CatalogoServicio {
    private final List<ProductoElectronico> inventario;

    public CatalogoServicio(List<ProductoElectronico> inventario) {
        this.inventario = List.copyOf(inventario);
    }

    public List<ResumenCategoria> generarResumen(){
        return inventario.stream()
                .collect(Collectors.groupingBy(
                        DispositivoElectronico::getCategoria,
                        Collectors.summarizingDouble(DispositivoElectronico::getPrecio)
                ))
                .entrySet().stream()
                .map(e -> new ResumenCategoria(
                        e.getKey(),
                        e.getValue().getCount(),
                        e.getValue().getAverage()
                ))
                .toList();
    }

    public void imprimirConsola(){
        inventario.forEach(d -> System.out.println("- " + d.obtenerDetallesTecnicos()));
    }
}
