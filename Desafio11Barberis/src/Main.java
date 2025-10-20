/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Alumno
 */
import Modelo.Conversor;
import Vista.VentanaConversor;
import Controlador.ControladorConversor;

public class Main {
    public static void main(String[] args) {
        VentanaConversor vista = new VentanaConversor();
        Conversor modelo = new Conversor();
        new ControladorConversor(vista, modelo);
        vista.setVisible(true);
    }
}
