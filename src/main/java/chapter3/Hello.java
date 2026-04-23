package chapter3;

import Java.io.IOException
import Java.io.PrintWriter
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet(urlPatterns= {"/chapter3/hello"})
public class Hello extends HttpServlet {
	public void doGet (
			HeetServletRequest request, HttpServletResponse response
		) throws ServletException,IOException{
		PrintWriter out=response.getWriter();
		out.println("Hello!");
		out.println(new java.uniti.Date());
	}
}