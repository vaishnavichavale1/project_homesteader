package com.test;
import jakarta.servlet.Servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;
import java.io.PrintWriter;


/**
 * Servlet implementation class FormInput
 */
@WebServlet("/FormInput")
public class FormInput extends  HttpServlet{
	private static final long serialVersionUID = 1L;
	

    /**
     * Default constructor. 
     */
    public FormInput() {
        // TODO Auto-generated constructor stub
    }
    private String name;
	private String email;
	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(Servlet config) throws ServletException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see Servlet#destroy()
	 */
	public void destroy() {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, jakarta.servlet.http.HttpServletResponse response) throws jakarta.servlet.ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		response.setContentType("Text/html");
		name=request.getParameter("usename");
		email=request.getParameter("email");
		PrintWriter out=response.getWriter();
		out.println("<html><body>");
		out.println(name+",Welcome to Servlet");
		out.println("Your mail is "+email);
		out.println("<body><html>");
		out.close();
	}

}
