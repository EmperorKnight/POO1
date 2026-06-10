package calculadora;

import javax.swing.*;

public class calculadora {
    public static void main(String[] args) {
        double area;
        String lectura;
        double radio;

        lectura = JOptionPane.showInputDialog("Ingrese el radio del circulo: ");

        radio = Double.parseDouble(lectura);
        area = Math.PI * Math.pow(radio, 2);

        JOptionPane.showMessageDialog(null, "El area del circulo es: " + area);
    }
}
