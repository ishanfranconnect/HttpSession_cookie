package h.a.w;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/product")
public class ProductPageServlet extends HttpServlet{
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter po=resp.getWriter();
		
		
//		getCookies() ye return kar raha h cookie type ke object ko issliye hmmare Cookie datatype bnana hoga 
		Cookie co[]=req.getCookies();
		
		boolean b=false;
		 String name="";
		 
		 if(co==null) {
			 po.println("You are a new user");
			 return;
		 } else {
			 for(Cookie c1:co) {
				 String tname=c1.getName();
				 if(tname.equals("SavedName")) {
					 b=true;
					 name=c1.getValue();
				 }
			 }
		 }
		 if(b==true) {
			 po.println(name+"Welcome to product page!!");
		 } else {
			 po.println("You are a new user");
		 }
		
		
	}

}
