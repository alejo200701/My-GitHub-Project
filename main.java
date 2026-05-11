import javax.swing.JOptionPane;

public class main {
    public static void main(String[] args) {
        String[] opciones = {"Suma", "Resta", "Multiplicación", "División", "Salir"};
        boolean ejecutar = true;

        while (ejecutar) {
            int seleccion = JOptionPane.showOptionDialog(
                null,
                "Seleccione la operación que desea realizar:",
                "Calculadora POO",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                opciones,
                opciones[0]
            );

            // Opción Salir o cerrar ventana
            if (seleccion == 4 || seleccion == -1) {
                ejecutar = false;
                break;
            }

            try {
                float n1 = Float.parseFloat(JOptionPane.showInputDialog("Ingrese el primer número:"));
                float n2 = Float.parseFloat(JOptionPane.showInputDialog("Ingrese el segundo número:"));
                
                calculadora op = null;

                switch (seleccion) {
                    case 0: op = new suma(); break;
                    case 1: op = new resta(); break;
                    case 2: op = new multiplicacion(); break;
                    case 3: 
                        if (n2 == 0) {
                            JOptionPane.showMessageDialog(null, "Error: No se puede dividir por cero.");
                        } else {
                            op = new division();
                        }
                        break;
                }

                if (op != null) {
                    float resultado = op.operacion(n1, n2);
                    JOptionPane.showMessageDialog(null, "El resultado es: " + resultado);
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Ingrese valores numéricos válidos.");
            } catch (NullPointerException e) {
                // Maneja el caso si el usuario cancela la entrada de números
            }
        }
    }
}