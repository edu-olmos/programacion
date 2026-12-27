mport java.awt.Color;
import java.awt.Graphics;

import javax.swing.JFrame;

public class Formulario extends JFrame {

    @Override
    public void paint(Graphics g) {
        // TODO Auto-generated method stub
        super.paint(g);
        g.setColor(Color.BLUE);
        g.drawLine(0, 0, getWidth(), getHeight());
        g.drawLine(getWidth(), 0, 0, getHeight());
    }

    public static void main(String[] args) {
        Formulario formulario1 = new Formulario();
        formulario1.setBounds(0, 0, 800, 600);
        formulario1.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        formulario1.setVisible(true);
    }

}