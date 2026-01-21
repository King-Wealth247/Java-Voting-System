/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package voting_system.BaseClasses;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import org.mindrot.jbcrypt.BCrypt;
import voting_system.*;
import voting_system.sessions.*;


public class adminClass {
    public static String adminID;
    public static String adminName;
    
    public static boolean Update(String ID, String Name, String email){
       
       try(Connection conn = dbConnect.getConnection()){
            PreparedStatement pst;

            String sql = "UPDATE voters SET voterID = ?, voterName = ?, voterEmail = ? WHERE voterID = ? AND badge = ?";

            pst = conn.prepareStatement(sql);
            pst.setString(1, ID);
            pst.setString(2, Name);
            pst.setString(3, email);
            pst.setString(4, AdminSession.getAdminID());
            pst.setString(5, "admin");
            
            int rows = pst.executeUpdate();
            if(rows > 0){
                AdminSession.setMessage("⏩: Updated Successfully");
                AdminSession.setAdminInfo(ID, Name);   
                
                return true;
            }else{
                AdminSession.setMessage("Updated Failed");
            }
        }catch(Exception e){
            AdminSession.setMessage(e.getMessage());
        }
       return false;
    }
    
    public static boolean Login(String email, String password){
        try(Connection conn = dbConnect.getConnection()){
            String sql = "SELECT * FROM voters WHERE voterEmail = ? AND badge = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, email);
            pst.setString(2, "admin");
            
            ResultSet rs = pst.executeQuery();
            
            if (rs.next()) {
                if(BCrypt.checkpw(password, rs.getString("voterPass"))){
                    AdminSession.setMessage("Login Successful");
                    AdminSession.setAdminInfo(rs.getString("voterID"), rs.getString("voterName"));
                    return true;
                }else{
                    UserSession.setMessage("The password is Incorrect");
                }
            }else{
                UserSession.setMessage("The Email is Incorrect");
            }
        }catch(Exception e){
            AdminSession.setMessage(e.getMessage());
        }
        return false;
    }
    
}
