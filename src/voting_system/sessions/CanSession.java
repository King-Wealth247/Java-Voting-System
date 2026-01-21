/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package voting_system.sessions;


public class CanSession {
    private static String canID;
    private static String canName;
    private static String message;
    public static boolean isCandidate;
    
    public static String winnerID;
    public static String winnerName;
    public static byte[] winnerPic;
    public static int winnerVotes;
    
    public static void setCanInfo(String CanID,  String CanName){
        canID = CanID;
        canName = CanName;
        isCandidate = true;
    }
    
    public static void clearCanInfo(){
        canID = "";
        canName = "";
        isCandidate = false;
    }
    
    public static void setMessage(String Message){
        message = Message;
    }
    
    public static String getCanID(){
        return canID;
    }
    
    public static String getCanName(){
        return canName;
    }
    
    public static String getMessage(){
        return message;
    }
    
    public static void setWinner(String ID, String name, int votes, byte[] pic){
        winnerID = ID;
        winnerName = name;
        winnerVotes = votes;
        winnerPic = pic;
    }
    
}
