package CLASES;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Polygon;
import javax.swing.JPanel;

public class PanelHerramientas extends JPanel{
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        this.setBackground(Color.black);
        g.setColor(Color.yellow);
        int cx = this.getWidth()/2;
        int cy = this.getHeight()/2;
        g.drawOval(100, 100, 400, 300);
        for (int i = 1; i <= 20; i++) {
            if (i%2==0) {
                g.setColor(Color.green);
                g.fillOval(cx+i, cy+i, 300-3*i,200-3*i);
            }else{
                g.setColor(Color.orange);
                g.fillOval(cx+i, cy+i, 300-3*i,200-3*i);
            }
        }
        g.setColor(Color.blue);
        g.fillArc(200, 300, 250, 250, 0, 90);
        g.setColor(Color.red);
        g.fillArc(200, 300, 250, 250, 90, 90);
        g.setColor(Color.yellow);
        g.fillArc(200, 300, 250, 250,180,90);
        g.setColor(Color.green);
        g.fillArc(200, 300, 250, 250,270,90);
        g.setColor(Color.yellow);
        g.fillArc(500,150,300,300,45,270);
        Polygon P = new Polygon();
        P.addPoint(400,500);
        P.addPoint(400,650);
        P.addPoint(600,500);
        g.setColor(Color.magenta);
        g.fillPolygon(P);
        g.setColor(Color.red);
        g.fillRoundRect(900,200,450,300,200,150);
    }
}
