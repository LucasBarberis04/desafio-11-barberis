package Controlador;

import Modelo.Conversor;
import Vista.VentanaConversor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class ControladorConversor implements ActionListener {
    private VentanaConversor vista;
    private Conversor modelo;

    public ControladorConversor(VentanaConversor vista, Conversor modelo) {
        this.vista = vista;
        this.modelo = modelo;
        this.vista.btnConvertir.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double valor = Double.parseDouble(vista.txtValor.getText());
            String conversion = (String) vista.comboConversion.getSelectedItem();
            double resultado;

            if (conversion.equals("Celsius a Fahrenheit")) {
                resultado = modelo.celsiusAFahrenheit(valor);
            } else {
                resultado = modelo.fahrenheitACelsius(valor);
            }

            vista.txtResultado.setText(String.format("%.2f", resultado));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "Ingrese un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
