package com.handler;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.services.*;

@WebServlet("/userpage")
public class UserPage extends HttpServlet{
	
	public void doGet(HttpServletRequest request,
			 HttpServletResponse response)
			 throws IOException, ServletException {
		Cookie cookies[] = request.getCookies();
		String name = "";
		String userid = "";
		String email = "";
		
		for(Cookie c : cookies) {
			if(c.getName().equals("name"))
				name = c.getValue();
			else if(c.getName().equals("userid"))
				userid = c.getValue();
			else if(c.getName().equals("email"))
				email = c.getValue();
		}
		
		if(userid=="" || name=="" || email=="") {
			response.sendRedirect("/WebApp");
		}
		else {
			request.setAttribute("userid", userid);
			request.setAttribute("name", name);
			request.setAttribute("email", email);
			request.getRequestDispatcher("userPage.jsp").forward(request, response);
		}
	}
	
}