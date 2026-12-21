package com.demo;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class StudentServlet extends HttpServlet{
	
	private static final long serialVersionUID=1L;
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		response.setContentType("text/html");
		
		PrintWriter out = response.getWriter();
		
		int id = Integer.parseInt(request.getParameter("id"));
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		int age = Integer.parseInt(request.getParameter("age"));
		
		//start html page and print the content 
		out.println("<html>");
		out.println("<body>");
		
		out.println("<h2>Student reistration Succsess</h2>");
		
        out.println("<p>Student ID: " + id + "</p>");
        out.println("<p> Student name : " + name + "</p>");
        out.println("<p> Student Email : " + email + "</P>");
        out.println("<p> Student age : " + age + "</p>" );
        
        out.println("</body></html>");
	}
}
