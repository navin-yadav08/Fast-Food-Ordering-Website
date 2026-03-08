//import java.io.IOException;
//import java.io.PrintWriter;
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import javax.servlet.RequestDispatcher;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//
//@WebServlet("/regform")
//public class Register extends HttpServlet {
//        @Override
//	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException ,IOException
//	{
//		PrintWriter out=res.getWriter();
//		
//		String myname = req.getParameter("name");
//		String myemail = req.getParameter("email");
//		String mypass = req.getParameter("pass");
//		System.out.print("Mynmae : "+ myname);
//		try
//		{
//			Class.forName("com.mysql.jdbc.Driver");
//			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/yt_demo","root","root");
//			
//			PreparedStatement ps = con.prepareStatement("insert into register values(?,?,?)");
//			ps.setString(1, myname);
//			ps.setString(2, myemail);
//			ps.setString(3, mypass);
//			
//			int count=ps.executeUpdate();
//			if(count>0) {
//				res.setContentType("text/html");
//				out.print("<h3 style='color:green'>User Regitered Succesfully</h3>");
//				
//				RequestDispatcher rd=req.getRequestDispatcher("/FastFoodHtml.html");
//				rd.include(req, res);
//			}
//			else {
//				res.setContentType("text/html");
//				out.print("<h3 style='color:red'>User not Regitered due to some error</h3>");
//				
//				RequestDispatcher rd=req.getRequestDispatcher("/registeration.jsp");
//				rd.include(req, res);
//			}
//		}
//		catch(Exception e) {
//			e.printStackTrace();
//			
//			res.setContentType("text/html");
//			out.print("<h3 style='color:red'>Exception Occured : "+e.getMessage()+"</h3>");
//			
//			RequestDispatcher rd=req.getRequestDispatcher("/registeration.jsp");
//			rd.include(req, res);
//		}
//	}
//}
