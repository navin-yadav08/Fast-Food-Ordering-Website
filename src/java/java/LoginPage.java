import java.io.IOException;
import java.io.PrintWriter;
import static java.lang.System.out;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LoginPage extends HttpServlet {

    /**
     *
     * @param request
     * @param response
     * @throws ServletException
     * @throws IOException
     * @throws SQLException
     */
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            PrintWriter out=response.getWriter();
            
            String a=request.getParameter("name1");
            String b=request.getParameter("pass1");
            
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/yt_demo","root","root");
            
            PreparedStatement ps = con.prepareStatement("select * from register where password=? and password=?");
            ps.setString(1, a);
            ps.setString(2, b);
            
            ResultSet rs= ps.executeQuery();
            
            if(rs.next()){
                
            }
            else{
                response.setContentType("text/html");
	        out.print("<h3 style='color:green'>User Regitered Succesfully</h3>");
				
                RequestDispatcher rd=request.getRequestDispatcher("/FastFoodHtml.html");
                rd.include(request, response);
            }
        } catch (Exception e) {
              e.printStackTrace();
              
              response.setContentType("text/html");
	     out.println("<h3 style='color:red'>Exception Occured : "+e.getMessage()+"</h3>");
			
              RequestDispatcher rd=request.getRequestDispatcher("/login.jsp");
              rd.include(request, response);
        }
    
          
      }
        
    }
        
        


    


