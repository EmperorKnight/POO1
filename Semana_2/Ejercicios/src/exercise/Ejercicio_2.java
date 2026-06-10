package exercise;

//2. Validador de fechas
//Sin usar la clase LocalDate, determinar si una fecha (día, mes, año) proporcionada por el
//usuario es válida. Se deben manejar meses de 30/31 días y la excepción de febrero en años
//bisiestos.

import java.util.List;
import java.util.Scanner;

public class Ejercicio_2 {
    public void exercise_2(){
        Scanner entrada = new Scanner(System.in);

        String fecha;
        int dia, mes, anio;
        List<String> meses = List.of("Enero, Febrero, Marzo, Abril, Mayo, Junio, Julio, Agosto, Septiembre, Octubre, Noviembre, Diciembre");
        List<Integer> mesIgual2 = List.of(4,6,9,11);

        while(true) {
            System.out.print("\nIntroduzca una fecha cualquiera en formato dd/MM/yyyy: ");
            fecha = entrada.nextLine();

            try {
                String[] date = fecha.split("/");

                if (date.length != 3) {
                    System.out.println("Formato inválido. Intente de nuevo");
                } else {
                    dia = Integer.parseInt(date[0]);
                    mes = Integer.parseInt(date[1]);
                    anio = Integer.parseInt(date[2]);
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("La fecha contiene valores no numéricos. Intentelo de nuevo");
            }
        }

        if(dia > 31){
            System.out.println("La fecha que introdujo es incorrecta. Los meses a lo mucho tienen 31 dias");
            if (mes > 12){
                System.out.println("En un año solo hay 12 meses");
            }
        }

        else if (dia > 0 && mes > 0){
            if(mes == 2 && (anio % 4 == 0) && dia > 29){
                System.out.println("En un año bisiesto, febrero tiene 29 dias");
            }
            else if(mes == 2 && dia > 28 && (anio % 4 != 0)){
                System.out.println("En un año, febrero tiene 28 dias");
            }
            else if(mesIgual2.contains(mes) && dia > 30){
                System.out.println("En " + meses.get(mes-1) + " no hay más de 30 dias");
            }
            else{
                System.out.println("La fecha que introdujo es correcta");
            }
            Principal.main(null);
        }
    }
}
