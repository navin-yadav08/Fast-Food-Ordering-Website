package Database;

import JavaEntity.User;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserDB {

    private Connection con;

    public UserDB(Connection con) {
        this.con = con;
    }

    public boolean SaveUser(User u) {
        boolean f = false;

        try {

            String q = "insert into register(name,email,pass)value(?,?,?)";
            PreparedStatement ps = this.con.prepareStatement(q);

            ps.setString(1, u.getName());
            ps.setString(2, u.getUserEmail());
            ps.setString(3, u.getUserPassword());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return f;
    }

    public boolean userLogin(User u) {
        boolean f = false;

        try {
            
            String q="select * form register where email=? and pass=?";
            PreparedStatement ps=this.con.prepareStatement(q);
            
            ps.setString(1, u.getUserEmail());
            ps.setString(2, u.getUserPassword());
            
            

        } catch (Exception e) {

            e.printStackTrace();
        }

        return true;
    }
}
