
package HelperClass;


import java.sql.*;


public class ConnectionProvide {
    
    
    private static ConnectionProvide con;
    
    public static ConnectionProvide getConnection(){
        try{
            
            if(con == null){
                //driver class load
                
                Class.forName("com.mysql.jdbc.Driver");
                
                //create a connection
                
                con =(ConnectionProvide) DriverManager.getConnection("jdbc:mysql://localhost:3306/yt_demo","root","root");
            }
        
    }catch(Exception e){
            e.printStackTrace();
    }
    
        return con;
}
}
