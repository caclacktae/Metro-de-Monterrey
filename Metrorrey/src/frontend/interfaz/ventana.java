package frontend.interfaz;
import java.awt.*;
import javax.swing.*;

public class ventana {
    public static void main(String[] args) {
        JFrame ventana = new JFrame("Metro de Monterrey"); //nombre de la ventana
        ventana.setSize(1500, 1000); //tamaño de la ventana
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //cuando se cierre la ventana, se cierra el programa
        ventana.setVisible(true);//ventana visible
        ventana.setLocationRelativeTo(null); //ventana centrada
        setLayout(new BorderLayout()); //distribución de la ventana
    }
}
