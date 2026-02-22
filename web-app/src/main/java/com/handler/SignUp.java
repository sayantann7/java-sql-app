package com.handler;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.services.*;

@WebServlet("/signup")
public class SignUp extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws IOException {
    }
    
    protected void doPost(HttpServletRequest request,
    					 HttpServletResponse response)
    					 throws IOException {
    	String userid = request.getParameter("userid");
    	String name = request.getParameter("name");
    	String email = request.getParameter("email");
    	String password = request.getParameter("password");
    	
    	response.setContentType("text/html");
    	try {
    		User signedUpUser = User.signUp(userid, name, email, password);
    		
    		Cookie useridCookie = new Cookie("userid", signedUpUser.userID);
    		response.addCookie(useridCookie);
    		Cookie nameCookie = new Cookie("name", signedUpUser.name);
    		response.addCookie(nameCookie);
    		Cookie emailCookie = new Cookie("email", signedUpUser.email);
    		response.addCookie(emailCookie);
    		
    		response.sendRedirect("/WebApp/userpage");
    	}catch(Exception e) {
    		System.out.println(e.getMessage());
    		response.getWriter().println("Error : "+e.getMessage());
    	}
    	
    }
}