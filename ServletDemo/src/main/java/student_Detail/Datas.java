package student_Detail;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.*;

@WebServlet("/Datas")
public class Datas extends HttpServlet {
	private static final long serialVersionUID = 1L;
  
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		RequestDispatcher rd = null;
	
		try{
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/student","root","Apex@123"
					);
			PreparedStatement ps = con.prepareStatement("SELECT* from Detail WHERE username = ? AND password = ?");
			
			ps.setString(1,username);
			ps.setString(2,password);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()){
				request.setAttribute("username",username);
				rd = request.getRequestDispatcher("WebServer");
				rd.forward(request, response);
			}else{
				rd = request.getRequestDispatcher("FrontEnd.html");
				PrintWriter out = response.getWriter();
				out.print("<p Style = 'color:red'>Invalid Username or Password</p>");
				rd.include(request, response);
			}
			con.close();
			
			
		}catch(Exception e){
			e.printStackTrace();
			}
	
	}

}
