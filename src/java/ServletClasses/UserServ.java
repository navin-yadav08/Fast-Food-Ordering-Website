
package ServletClasses;

import Database.UserDB;
import HelperClass.ConnectionProvide;

import JavaEntity.User;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.*;



@WebServlet(name = "UserServ", urlPatterns = {"/UserServ"})
public class UserServ extends HttpServlet {

  
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

         PrintWriter out = response.getWriter();
         
         String name=request.getParameter("name");
         String email=request.getParameter("email");
         String pass=request.getParameter("pass");
         
         User u=new User(name,email,pass);
         
         UserDB udb=new UserDB((Connection) ConnectionProvide.getConnection());      
         
         if(udb.SaveUser(u)){
          out.println("user are sign us succesfully"); 
         }
         else{
             out.println("user please agian try");
         }
    }

}
