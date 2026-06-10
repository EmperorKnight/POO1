import Modelo.Cancion;
import Service.ReproductorMusica;

public class Main {
    public static void main(String[] args) {
        var reproductor = new ReproductorMusica();
        reproductor.agregarCancion(
                new Cancion(
                        "Bohemian Rapsody",
                        "Queen",
                        354
                ));

        reproductor.agregarCancion(
                new Cancion(
                        "Imagine",
                        "John Lennon",
                        183
                ));

        reproductor.insertarEnPosicion(1,
                new Cancion(
                        "Yesterday",
                        "The beattles",
                        135
                ));

        reproductor.siguiente();
        reproductor.obtenerActual();
    }
}
