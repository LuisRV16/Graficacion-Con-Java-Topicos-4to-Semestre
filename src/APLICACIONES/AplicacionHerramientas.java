package APLICACIONES;

import CLASES.PanelHerramientas;
import javax.swing.JFrame;
public class AplicacionHerramientas {
    public static void main(String[] args) {
        JFrame X = new JFrame();
        X.setSize(500,500);
        X.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        X.setVisible(true);
        PanelHerramientas A = new PanelHerramientas();
        X.add(A);
    }
    
}
