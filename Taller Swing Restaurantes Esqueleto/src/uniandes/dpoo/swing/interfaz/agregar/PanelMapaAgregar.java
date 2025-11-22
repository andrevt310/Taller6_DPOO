package uniandes.dpoo.swing.interfaz.agregar;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

@SuppressWarnings("serial")
public class PanelMapaAgregar extends JPanel implements MouseListener
{
    /**
     * La etiqueta donde se muestra el mapa y donde se debe marcar la ubicación del nuevo restaurante
     */
    private JLabel labMapa;

    /**
     * La coordenada X del nuevo restaurante
     */
    private int x;

    /**
     * La coordenada Y del nuevo restaurante
     */
    private int y;

    public PanelMapaAgregar( )
    {
        labMapa = new JLabel( new ImageIcon( "./imagenes/mapa.png" ) ) {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(Color.RED);
            g.fillOval(x - 3, y - 3, 7, 7);
        }
    };
    
    labMapa.setBorder(new LineBorder(Color.DARK_GRAY));
    labMapa.addMouseListener(this);

    setLayout(new BorderLayout()); 
    add(labMapa, BorderLayout.CENTER);

    x = -10;
    y = -10;
    }
  

    /**
     * Retorna las coordenadas del restaurante
     * @return
     */
    public int[] getCoordenadas( )
    {
        return new int[]{ x, y };
    }

    @Override
    public void mouseClicked( MouseEvent e )
    {
        this.x = e.getX( );
        this.y = e.getY( );
        labMapa.repaint( );
    }

    @Override
    public void mousePressed( MouseEvent e )
    {
    }

    @Override
    public void mouseReleased( MouseEvent e )
    {
    }

    @Override
    public void mouseEntered( MouseEvent e )
    {
    }

    @Override
    public void mouseExited( MouseEvent e )
    {
    }

}
