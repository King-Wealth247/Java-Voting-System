/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package voting_system.sessions;


public class AdminSession {
    public static String adminID;
    public static String adminName;
    public static String message;
    public static boolean isAdmin;
    
    public static void setAdminInfo(String ID,  String Name){
        adminID = ID;
        adminName = Name;
        isAdmin = true;
    }
    
    public static void setIsAdmin(){
        isAdmin = true;
    }
    
    public static void clearIsAdmin(){
        isAdmin = false;
    }
    
    public static void clearAdminInfo(){
        adminID = "";
        adminName = "";
        isAdmin = false;
    }
    
    public static void setMessage(String Message){
        message = Message;
    }
    
    public static String getAdminID(){
        return adminID;
    }
    
    public static String getAdminName(){
        return adminName;
    }
    
    public static String getMessage(){
        return message;
    }
    
}
