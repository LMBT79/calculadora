import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Calculadora extends JFrame {
    private JTextField display;
    private int memoria = 0;
    private ArrayList<String> historial;
    private int operando1 = 0;
    private String operador = "";

    public Calculadora() {
        historial = new ArrayList<>();
        setTitle("Calculadora");
        setSize(400, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Display
        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        add(display, BorderLayout.NORTH);

        // Panel de botones
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(5, 4, 5, 5));

        String[] botones = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "C", "=", "+",
                "M+", "MR", "%", "Historial"
        };

        for (String texto : botones) {
            JButton boton = new JButton(texto);
            boton.setFont(new Font("Arial", Font.BOLD, 18));
            boton.addActionListener(new BotonListener());
            panelBotones.add(boton);
        }

        add(panelBotones, BorderLayout.CENTER);
    }

    private class BotonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String comando = e.getActionCommand();

            switch (comando) {
                case "C":
                    display.setText("");
                    operando1 = 0;
                    operador = "";
                    break;
                case "=":
                    if (!operador.isEmpty()) {
                        int operando2 = Integer.parseInt(display.getText());
                        int resultado = calcularResultado(operando1, operando2, operador);
                        display.setText(String.valueOf(resultado));
                        historial.add(operando1 + " " + operador + " " + operando2 + " = " + resultado);
                        operador = "";  // Resetea el operador después de cada cálculo
                    }
                    break;
                case "M+":
                    memoria = Integer.parseInt(display.getText());
                    break;
                case "MR":
                    display.setText(String.valueOf(memoria));
                    break;
                case "%":
                    int valor = Integer.parseInt(display.getText());
                    int resultadoPorcentaje = valor / 100;
                    display.setText(String.valueOf(resultadoPorcentaje));
                    historial.add(valor + " % = " + resultadoPorcentaje);
                    break;
                case "Historial":
                    mostrarHistorial();
                    break;
                case "+":
                case "-":
                case "*":
                case "/":
                    operando1 = Integer.parseInt(display.getText());
                    operador = comando;
                    display.setText(""); // Limpiar el display para ingresar el siguiente operando
                    break;
                default: // Números
                    display.setText(display.getText() + comando);
                    break;
            }
        }

        private int calcularResultado(int op1, int op2, String operador) {
            switch (operador) {
                case "+": return op1 + op2;
                case "-": return op1 - op2;
                case "*": return op1 * op2;
                case "/": return (op2 != 0) ? op1 / op2 : 0; // Control de error: división por cero
                default: return 0;
            }
        }

        private void mostrarHistorial() {
            StringBuilder sb = new StringBuilder("Historial de Operaciones:\n");
            for (String operacion : historial) {
                sb.append(operacion).append("\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString(), "Historial", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Calculadora calculadora = new Calculadora();
            calculadora.setVisible(true);
        });
    }
}

