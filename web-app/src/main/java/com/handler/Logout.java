package com.handler;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;

import com.services.*;

@WebServlet("/logout")
public class Logout extends HttpServlet {
	
    protected void doPost(HttpServletRequest request,
    					 HttpServletResponse response)
    					 throws IOException {
    	
    	response.setContentType("text/html");
    	try {
    		Cookie useridCookie = new Cookie("userid", "");
    		useridCookie.setMaxAge(0);
    		response.addCookie(useridCookie);
    		Cookie nameCookie = new Cookie("name", "");
    		nameCookie.setMaxAge(0);
    		response.addCookie(nameCookie);
    		Cookie emailCookie = new Cookie("email", "");
    		emailCookie.setMaxAge(0);
    		response.addCookie(emailCookie);
    		
    		response.sendRedirect("/WebApp");
    	}catch(Exception e) {
    		System.out.println(e.getMessage());
    		response.getWriter().println("Error : "+e.getMessage());
    	}
    	
    }
}