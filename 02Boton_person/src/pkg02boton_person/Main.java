
package pkg02boton_person;

import java.awt.*;
import javax.swing.*;
public class Main extends JButton{
    private int radio;
    private String texto="vacio";
    
    public Main (){this.texto="Aceptar";}
    public Main (String text){
        super(text);
        setFocusPainted(false);
        
    }
    //Getters & Setters
    public int getRadio() {return radio;}
    public void setRadio(int radio) {
        this.radio = radio;
        revalidate();
        repaint();
    }
    public String getTexto() {return texto;}
    public void setTexto(String texto) {
        this.texto = texto;
    }
    
    protected void paintComponent (Graphics g){
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        if(getModel().isArmed()) {g2.setColor(getBackground().darker());}
        else if (getModel().isRollover()) {g2.setColor(getBackground().brighter());}
        else g2.setColor(getBackground());
        
        g2.fillRoundRect(x:0, y:0, getWidth(), getHeight(), radio, radio);
        
        FontMetrics fm = g2.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(getText()))/2;
        int y = (getHeight() - fm.getAscent())/2 -2;
        g2.setColor(getForeground());
        g2.drawString(getText(), x, y);
        
        g2.dispose();
    }
    
    public static void main(String[] args) {
        
        
    }
    
}
