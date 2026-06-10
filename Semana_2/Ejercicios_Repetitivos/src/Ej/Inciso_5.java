package Ej;

public class Inciso_5 {
    public void inci5() {

        int numPrimo = 5;
        int rango = 10000;
        int contador = 0;

        for (int i = 1; i < rango; i++){
            contador += 1;
            if(i == numPrimo) {
                System.out.println(contador);
                System.out.println("Encontrado");
                break;
            }
        }
    }
}
