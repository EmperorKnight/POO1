package Ej;

public class Inciso_4 {
    public void inci4() {

        String[] archivos = {"index.php", "config.sql", "style.css"};

        for(String recorrer : archivos){
            if(!recorrer.endsWith(".sql") && !recorrer.endsWith(".php")){
                System.out.println("El archivo " + recorrer + " no tiene extensión '.sql' o '.php'");
            }
        }
    }
}
