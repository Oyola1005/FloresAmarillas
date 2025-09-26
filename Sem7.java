package sem7;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.Timer;


public class Sem7 extends JPanel implements ActionListener {

    // Clase interna para representar una flor
    class Flor {
        int x, y;
        int dx, dy;
        int tamaño = 40;

        public Flor(int x, int y, int dx, int dy) {
            this.x = x;
            this.y = y;
            this.dx = dx;
            this.dy = dy;
        }

        public void mover(int ancho, int alto) {
            x += dx;
            y += dy;

            if (x < 0 || x + tamaño > ancho) dx *= -1;
            if (y < 0 || y + tamaño > alto) dy *= -1;
        }

        public void dibujar(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setColor(Color.YELLOW);

            for (int i = 0; i < 8; i++) {
                double angle = i * Math.PI / 4;
                int px = x + (int) (Math.cos(angle) * 15);
                int py = y + (int) (Math.sin(angle) * 15);
                g2.fillOval(px, py, 15, 15);
            }

            g2.setColor(Color.ORANGE);
            g2.fillOval(x + 10, y + 10, 15, 15);
        }
    }

    private java.util.List<Flor> flores;
    private Timer timer;

    public Sem7() {
        flores = new ArrayList<>();
        Random rand = new Random();

        for (int i = 0; i < 10; i++) {
            int x = rand.nextInt(700);
            int y = rand.nextInt(500);
            int dx = rand.nextBoolean() ? 1 : -1;
            int dy = rand.nextBoolean() ? 1 : -1;
            flores.add(new Flor(x, y, dx, dy));
        }

        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        setBackground(Color.WHITE);

        for (Flor flor : flores) {
            flor.dibujar(g);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        for (Flor flor : flores) {
            flor.mover(getWidth(), getHeight());
        }
        repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Flores Amarillas en Movimiento");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setSize(800, 600);
            ventana.setLocationRelativeTo(null);
            ventana.add(new Sem7());
            ventana.setVisible(true);
        });
    }
}
