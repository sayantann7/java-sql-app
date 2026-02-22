package com.handler;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.services.*;

@WebServlet("/signin")
public class SignIn extends HttpServlet {
    
    public void doPost(HttpServletRequest request,
    					 HttpServletResponse response)
    					 throws IOException {
    	String userid = request.getParameter("userid");
    	String password = request.getParameter("password");
    	
    	response.setContentType("text/html");
    	try {
    		User signedInUser = User.signIn(userid, password);
    		
    		Cookie useridCookie = new Cookie("userid", signedInUser.userID);
    		response.addCookie(useridCookie);
    		Cookie nameCookie = new Cookie("name", signedInUser.name);
    		response.addCookie(nameCookie);
    		Cookie emailCookie = new Cookie("email", signedInUser.email);
    		response.addCookie(emailCookie);
    		
    		response.sendRedirect("/WebApp/userpage");
    	}catch(Exception e) {
    		System.out.println(e.getMessage());
    		response.getWriter().println("Error : "+e.getMessage());
    	}
    	
    }
}