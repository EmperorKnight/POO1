import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<String> colores = new HashSet<>();

        colores.add("Rojo");
        colores.add("Azul");
        colores.add("Verde");
        colores.add("Morado");

        boolean comprobar = colores.add("Rojo");

        System.out.println("Se agrego con exito? " + comprobar);

        System.out.println("Cantidad de colores: " + colores.size());

        for (String color : colores) {
            System.out.println("Color: " + color);
        }






        comprobar = colores.remove("Morado");
        System.out.println("\nSe elimino con exito? " + comprobar);

        System.out.println("Cantidad de colores: " + colores.size());

        for(String color : colores){
            System.out.println("Color: " + color);
        }
    }
}
