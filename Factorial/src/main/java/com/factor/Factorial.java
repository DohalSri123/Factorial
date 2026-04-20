package com.factor;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/fact")
public class Factorial extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("name");
		int number  = Integer.parseInt(request.getParameter("number"));
		
		PrintWriter out = response.getWriter();
		
		if(number < 0) {
			out.print("<h1> We are in doGet() </h1>");
			out.print("<h1>Hello "+name+"Please enter positive number"+"</h1>" );
			
		}else {
			int num = Fact.getFact(number);
			out.print("<h1> We are in doGet() </h1>");
			out.print("<h1>Hello "+name+" Factorial is "+num+"</h1>" );
		}
		
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String name = request.getParameter("name");
		int number  = Integer.parseInt(request.getParameter("number"));
		
		PrintWriter out = response.getWriter();
		
		if(number < 0) {
			out.print("<h1> We are in doPost() </h1>");
			out.print("<h1>Hello "+name+"Please enter positive number"+"</h1>" );
			
		}else {
			int num = Fact.getFact(number);
			out.print("<h1> We are in doPost() </h1>");
			out.print("<h1>Hello "+name+" Factorial is "+num+"</h1>" );
		}
		
	}

}
