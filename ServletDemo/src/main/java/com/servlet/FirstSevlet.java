package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/FirstSevlet")
public class FirstSevlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
 
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.getWriter();
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		//getting form values
		String user = request.getParameter("userName");
		String pass = request.getParameter("userPass");
		
//		out.println("UserName :"+user);
//		out.println("Password :"+pass);
		
//		simple validation
		if(user.equals("admin") && pass.equals("1234")){
			RequestDispatcher rd = request.getRequestDispatcher("WelcomeServlet");
			rd.forward(request,response);
		}
		else{
			out.println("<h3 style = 'color : red'>Invalid username or password</h3>");
			RequestDispatcher rd = request.getRequestDispatcher("index.html");
			rd.include(request, response);
		}
//		out.println("<h2> Welcome! Login Successful</h2>");
	}

		
	
	

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request,response);
	}
}
 