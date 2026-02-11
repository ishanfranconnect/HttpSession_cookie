package h.a.w;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/home")
public class HomePageServlet extends HttpServlet{
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter po=resp.getWriter();
		String n=req.getParameter("nametextbox");
		po.println(n+"You are on Home Page!!!");
		Cookie c=new Cookie("SavedName",n);
		resp.addCookie(c);
		
		po.println("<a href='product'>Go to product page!!</a>");
	}

}
