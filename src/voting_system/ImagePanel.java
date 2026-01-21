/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package voting_system;

import java.awt.*;
import javax.swing.*;

/**
 *
 * @author SOP
 */
public class ImagePanel extends JPanel{
    private Image bgImage;
    
    public ImagePanel(String imagePath){
        bgImage = new ImageIcon(imagePath).getImage();
        
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
    }
}
