package uniandes.dpoo.swing.interfaz.mapa;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

import uniandes.dpoo.swing.mundo.Restaurante;

@SuppressWarnings("serial")
public class PanelMapaVisualizar extends JPanel
{
    /**
     * La etiqueta donde se dibuja el mapa y se hacen las señales de los restaurantes
     */
    private JLabel labMapa;

    /**
     * La lista de restaurantes que se están dibujando en el mapa
     */
    private List<Restaurante> restaurantes;

    public PanelMapaVisualizar( )
    {
        setLayout(new BorderLayout());

        labMapa = new JLabel(new ImageIcon("./imagenes/mapa.png"))
        {
            @Override
            protected void paintComponent(Graphics g)
            {
                super.paintComponent(g);

                if (restaurantes != null)
                {
                    Graphics2D g2d = (Graphics2D) g;

                    for (Restaurante r : restaurantes)
                    {
                        g2d.setColor(Color.RED);
                        g2d.fillOval(r.getX() - 3, r.getY() - 3, 7, 7);
                        g2d.setColor(Color.BLACK);
                        g2d.drawString(r.getNombre(), r.getX() + 5, r.getY() - 5);
                    }
                }
            }
        };

        labMapa.setBorder(new LineBorder(Color.DARK_GRAY));
        add(labMapa, BorderLayout.CENTER);
    }


    /**
     * Actualiza la lista de restaurantes y llama al método repaint() para que se actualice el mapa
     * @param nuevosRestaurantes
     */
    public void actualizarMapa(List<Restaurante> nuevosRestaurantes)
    {
        this.restaurantes = nuevosRestaurantes;
        labMapa.repaint();
    }
}
