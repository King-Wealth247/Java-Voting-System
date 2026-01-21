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
public class Imaging {
    public void setImage(JButton Btn, String ImagePath){
        ImageIcon icon = new ImageIcon(getClass().getResource(ImagePath));
        Image img = icon.getImage();
        Image scaledImg = img.getScaledInstance(Btn.getWidth()-20, Btn.getHeight()-20, Image.SCALE_SMOOTH);
        Btn.setIcon(new ImageIcon(scaledImg));
    }
    
    public void setImage(JLabel Lbl, String ImagePath){
        ImageIcon icon = new ImageIcon(getClass().getResource(ImagePath));
        Image img = icon.getImage();
        Image scaledImg = img.getScaledInstance(Lbl.getWidth()-20, Lbl.getHeight()-20, Image.SCALE_SMOOTH);
        Lbl.setIcon(new ImageIcon(scaledImg));
    }
}
