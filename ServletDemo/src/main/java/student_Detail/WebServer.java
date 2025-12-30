package student_Detail;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/WebServer")
public class WebServer extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
  
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.getWriter();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		String username = (String)request.getAttribute("username");
		out.println("<html><body>");
		out.println("<h2> Welcome,"+username+"</h2>");
		out.println("<p>you have Succesfully Logged in used Servlet</p>");
		out.println("</body></html>");
//		out.println("<h2> Welcome! Login Successful</h2>");
//		doGet(request,response);
		
//		 response.setContentType("text/html");
//		    PrintWriter out = response.getWriter();
//
//		
//		    String username = request.getParameter("username");
//		    String password = request.getParameter("password");
//
//		   
//		    out.println("<h2>Username: " + username + "</h2>");
//		    out.println("<h2>Password: " + password + "</h2>");

	}

}
