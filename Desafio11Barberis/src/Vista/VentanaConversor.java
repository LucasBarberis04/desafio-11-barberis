package Vista;

import javax.swing.*;
import java.awt.*;

public class VentanaConversor extends JFrame {

    public JButton btnConvertir;
    public JComboBox<String> comboConversion;
    public JTextField txtValor;
    public JTextField txtResultado;

    public VentanaConversor() {
        // Inicializar componentes
        txtValor = new JTextField(10);
        txtResultado = new JTextField(10);
        txtResultado.setEditable(false);

        btnConvertir = new JButton("Convertir");
        comboConversion = new JComboBox<>(new String[]{"Celsius a Fahrenheit", "Fahrenheit a Celsius"});

        JLabel lblValor = new JLabel("Valor");
        JLabel lblResultado = new JLabel("Resultado");

        // Colores
        Color azulOscuro = new Color(25, 42, 86);
        Color blanco = Color.WHITE;

        // Fondo general
        this.getContentPane().setBackground(azulOscuro);

        // Colores de componentes
        lblValor.setForeground(blanco);
        lblResultado.setForeground(blanco);

        txtValor.setBackground(blanco);
        txtValor.setForeground(azulOscuro);
        txtResultado.setBackground(blanco);
        txtResultado.setForeground(azulOscuro);

        comboConversion.setBackground(blanco);
        comboConversion.setForeground(azulOscuro);

        btnConvertir.setBackground(blanco);
        btnConvertir.setForeground(azulOscuro);

        // Layout simple con BoxLayout
        JPanel panel = new JPanel();
        panel.setBackground(azulOscuro);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Filas
        JPanel fila1 = new JPanel();
        fila1.setBackground(azulOscuro);
        fila1.add(lblValor);
        fila1.add(txtValor);

        JPanel fila2 = new JPanel();
        fila2.setBackground(azulOscuro);
        fila2.add(comboConversion);

        JPanel fila3 = new JPanel();
        fila3.setBackground(azulOscuro);
        fila3.add(btnConvertir);

        JPanel fila4 = new JPanel();
        fila4.setBackground(azulOscuro);
        fila4.add(lblResultado);
        fila4.add(txtResultado);

        // Agregar filas al panel principal
        panel.add(fila1);
        panel.add(Box.createVerticalStrut(10));
        panel.add(fila2);
        panel.add(Box.createVerticalStrut(10));
        panel.add(fila3);
        panel.add(Box.createVerticalStrut(10));
        panel.add(fila4);

        // Configurar JFrame
        this.setContentPane(panel);
        this.pack();
        this.setTitle("Conversor de Temperatura");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null); // Centrar ventana
    }
}
