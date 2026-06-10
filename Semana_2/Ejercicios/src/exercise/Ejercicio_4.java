package exercise;

//4. El patrón de estrategia
//Tiene un if…else de 10 niveles para calcular descuentos según el tipo de cliente. Investigue
//porque los desarrolladores dicen que “muchos if seguidos son olor de código (code smell)” y
//proponga una alternativa inicial usando un switch mejorado o discutir como los objetos
//podrían reemplazar estas decisiones en el futuro.

public class Ejercicio_4 {
    public void exercise_4(){
        String categoria = "Exelencia Academica";

        int descuento = switch(categoria){
            case "Becado Total" -> 100;
            case "Becado Parcial" -> 50;
            case "Excelencia Academica" -> 40;
            case "Hijo Personal" -> 30;
            case "Deportista" -> 25;
            case "Convenio Empresarial" -> 20;
            case "Pago Anticipado" -> 15;
            case "Graduado" -> 10;
            case "Segunda carrera" -> 5;
            default -> 0;
        };

        System.out.println("El descuento aplicado es del: " + descuento + "%");
    }
}
