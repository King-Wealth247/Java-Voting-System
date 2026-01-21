/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package voting_system;

import voting_system.BaseClasses.*;

/**
 *
 * @author SOP
 */
public class VOTING_SYSTEM {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        new progressBar().setVisible(true);
        try{
            Thread.sleep(6100);
            //This pauses the code for a given number of milliseconds.
        }catch(Exception err){
             err.getMessage();
        }
        new Index().setVisible(true);
    }
    
}
