
package voting_system.BaseClasses;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.io.*;

import voting_system.*;
import voting_system.BaseClasses.*;
import voting_system.sessions.*;



public class candidateClass {
   public static boolean registerCandidate(String canID, String name, String description, String email, String password, FileInputStream fis, File selectedFile){
       
       try (Connection conn = dbConnect.getConnection()) {
            // Check if email already exists
            String sql = "SELECT * FROM candidates WHERE canEmail = ?";
            PreparedStatement checkPst = conn.prepareStatement(sql);
            checkPst.setString(1, email);
            ResultSet rs = checkPst.executeQuery();
            if (rs.next()) {
                CanSession.setMessage("The candidate already exists in the System.");
                return false;
            }

            // Insert new user
            sql = "INSERT INTO candidates (canID, canName, canPhoto, Description, canEmail, canPassword) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, canID);
            pst.setString(2, name);
            pst.setBinaryStream(3, fis , (int) selectedFile.length());
            pst.setString(4, description);
            pst.setString(5, email);
            pst.setString(6, password);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                CanSession.setMessage("Successful Registration");
                return true;
            } else {
                CanSession.setMessage("Registration Failed");
            }

            pst.close();
            rs.close();

        } catch (Exception e) {
            CanSession.setMessage(e.getMessage());
        }
       return false;
   } 
   
   public static boolean Update(String ID, String Name, String desc, String email, FileInputStream fis, File selectedFile){
       
       try(Connection conn = dbConnect.getConnection()){
            PreparedStatement pst;
            if(fis != null && selectedFile != null){
                String sql = "UPDATE candidates SET canID = ?, canName = ?, Description = ?, canPhoto = ?, canEmail = ? WHERE canID = ?";
                pst = conn.prepareStatement(sql);
                pst.setString(1, ID);
                pst.setString(2, Name);
                pst.setString(3, desc);
                pst.setBinaryStream(4, fis, (int) selectedFile.length());
                pst.setString(5, email);
                pst.setString(6, CanSession.getCanID());

            }else{
                String sql = "UPDATE candidates SET canID = ?, canName = ?, Description = ?, canEmail = ? WHERE canID = ?";
                pst = conn.prepareStatement(sql);
                pst.setString(1, ID);
                pst.setString(2, Name);
                pst.setString(3, desc);
                pst.setString(4, email);
                pst.setString(5, CanSession.getCanID());                
                
            }
            
            int rows = pst.executeUpdate();
            if(rows > 0){
                CanSession.setMessage("⏩: Updated Successfully");
                CanSession.setCanInfo(ID, Name);   
                
                return true;
            }else{
                CanSession.setMessage("Update Failed");
            }
            
            pst.close();
        }catch(Exception e){
            CanSession.setMessage(e.getMessage());
        }
       return false;
   }
   
   
   public static boolean Delete(String ID){
       try (Connection conn = dbConnect.getConnection()){
           String sql = "DELETE FROM candidates WHERE canID = ?";
           PreparedStatement pst = conn.prepareStatement(sql);
           pst.setString(1, ID);
           
           int rows = pst.executeUpdate();
           if(rows > 0){
               CanSession.setMessage("❌: Deleted Successfully");
               return true;
           }else{
               CanSession.setMessage("Deletion Failed");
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
            String sql = "SELECT * FROM candidates WHERE canEmail = ? AND canPassword = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, email);
            pst.setString(2, password);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                //Storing Candidate info in Session
                CanSession.setCanInfo(rs.getString("canID"), rs.getString("canName"));
                CanSession.setMessage("Login Successful");
                
                return true;
            }else{
                CanSession.setMessage("Invalid email or password");
            }
            pst.close();
            rs.close();

        } catch (Exception e) {
            e.printStackTrace();
            CanSession.setMessage(e.getMessage());
        }
       return false;
   }
   
   public static int countVotes(){
       try(Connection conn = dbConnect.getConnection()){
           String sql= "SELECT COUNT(*) AS total_votes FROM votes";
           PreparedStatement pst = conn.prepareStatement(sql);
           ResultSet rs = pst.executeQuery();
           
           while(rs.next()){
               return rs.getInt("total_votes");
           }
       }catch(Exception e){
           e.getMessage();
       }
       return 1;
   }
   
   public static void getWinner(){
       try(Connection conn = dbConnect.getConnection()){
           String sql= "SELECT * FROM vote_results LIMIT 1";
           PreparedStatement pst = conn.prepareStatement(sql);
           ResultSet rs = pst.executeQuery();
           
           while(rs.next()){
               CanSession.setWinner(rs.getString("canID"), rs.getString("canName"), rs.getInt("total_votes"), rs.getBytes("canPhoto"));
           }
       }catch(Exception e){
           e.getMessage();
       }

   }
}
