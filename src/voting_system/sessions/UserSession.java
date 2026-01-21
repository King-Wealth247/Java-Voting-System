/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package voting_system.sessions;


public class UserSession {
    private static String userID;
    private static String userName;
    private static String message;
    public static boolean isVoter;
    
    public static void setUserInfo(String UserID,  String UserName){
        userID = UserID;
        userName = UserName;
        isVoter = true;
    }
    
    public static void clearUserInfo(){
        userID = "";
        userName = "";
        isVoter = false;
    }
    
    public static void setMessage(String Message){
        message = Message;
    }
    
    public static String getUserID(){
        return userID;
    }
    
    public static String getUserName(){
        return userName;
    }
    
    public static String getMessage(){
        return message;
    }
}
