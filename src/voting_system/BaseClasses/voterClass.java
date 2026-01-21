/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package voting_system.BaseClasses;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import org.mindrot.jbcrypt.BCrypt;
import voting_system.*;
import voting_system.sessions.*;

/**
 *
 * @author SOP
 */
public class voterClass {
    public static boolean Register(String ID, String name, String email, String password){
        
        try (Connection conn = dbConnect.getConnection()) {
            // Check if email already exists
            String sql = "SELECT * FROM voters WHERE voterEmail = ?";
            PreparedStatement checkPst = conn.prepareStatement(sql);
            checkPst.setString(1, email);
            ResultSet rs = checkPst.executeQuery();
            if (rs.next()) {
                UserSession.setMessage("Email already used by someone else");
                return false;
            }

            // Insert new user
            sql = "INSERT INTO voters (voterID, voterName, voterEmail, voterPass) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, ID);
            pst.setString(2, name);
            pst.setString(3, email);
            pst.setString(4, password);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                UserSession.setMessage("✅ Registered successfully!");
                return true;
            } else {
                UserSession.setMessage("Registration failed!");
            }
            
            pst.close();
            rs.close();

        } catch (Exception e) {
            e.printStackTrace();
            UserSession.setMessage(e.getMessage());
        }
        return false;
    }
    
    public static boolean Delete(String ID){
       try (Connection conn = dbConnect.getConnection()){
           String sql = "DELETE FROM voters WHERE voterID = ? AND badge = ?";
           PreparedStatement pst = conn.prepareStatement(sql);
           pst.setString(1, ID);
           pst.setString(2, "user");
           
           int rows = pst.executeUpdate();
           if(rows > 0){
               UserSession.setMessage("❌: Deleted Successfully");
               return true;
           }else{
               UserSession.setMessage("Deletion Failed");
           }
           
           pst.close();
       }catch(Exception e){
           CanSession.setMessage(e.getMessage());
       }
       return false;
    }
    
    public static boolean Login(String email, String password){
        try (Connection conn = dbConnect.getConnection()) {
            // Check if email already exists
            String sql = "SELECT * FROM voters WHERE voterEmail = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, email);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                if(BCrypt.checkpw(password, rs.getString("voterPass"))){
                    UserSession.setMessage("Login Successful");
                    UserSession.setUserInfo(rs.getString("voterID"), rs.getString("voterName"));
                    return true;
                }else{
                    UserSession.setMessage("The password is Incorrect");
                }
            }else{
                UserSession.setMessage("The Email is Incorrect");
            }
            pst.close();
            rs.close();

        } catch (Exception e) {
            AdminSession.setMessage(e.getMessage());
        }
        return false;
    }
    
    public static void setHasVoted(String ID){
        try(Connection conn = dbConnect.getConnection()){
            String sql = "UPDATE `voters` SET `hasVoted` = 1 WHERE voterID = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, ID);
            int rows = pst.executeUpdate();
            
            if (rows <= 0){
                UserSession.setMessage("Could not set Voter's vote status.");
            }
        }catch(Exception e){
            UserSession.setMessage(e.getMessage());
            System.out.println(e.getMessage());
        }
    }
    
    public static void undoHasVoted(String ID){
        try(Connection conn = dbConnect.getConnection()){
            String sql = "UPDATE `voters` SET `hasVoted` = 0 WHERE voterID =  ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, ID);
            int rows = pst.executeUpdate();
            if (rows <= 0){
                UserSession.setMessage("Could not undo Voter's vote status.");
            }
        }catch(Exception e){
            UserSession.setMessage(e.getMessage());
            System.out.println(e.getMessage());
        }
    }
    
    public static boolean hasVoted(){
        String ID = UserSession.getUserID();
        //String ID = (!UserSession.getUserID().equals("")) ? UserSession.getUserID() || AdminSession.getAdminID();
        if(UserSession.getUserID().equals("")){
            ID = AdminSession.getAdminID();
        }
        
        try (Connection conn = dbConnect.getConnection()){
            String sql = "SELECT hasVoted FROM voters WHERE voterID = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, ID);
            
            ResultSet rs = pst.executeQuery();
            while(rs.next()){
                boolean has_Voted = rs.getBoolean("hasVoted");
                if(has_Voted){
                    return true;
                }
            }   
        }catch(Exception e){
            UserSession.setMessage(e.getMessage());
        }
        
        return false;
    }
}
