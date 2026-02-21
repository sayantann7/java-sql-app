package com.handler;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.services.*;

@WebServlet("/signin")
public class SignIn extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws IOException {
    }
    
    protected void doPost(HttpServletRequest request,
    					 HttpServletResponse response)
    					 throws IOException {
    	String userid = request.getParameter("userid");
    	String password = request.getParameter("password");
    	
    	response.setContentType("text/html");
    	try {
    		User signedInUser = User.signIn(userid, password);
    		request.setAttribute("userid", signedInUser.userID);
    		request.setAttribute("name", signedInUser.name);
    		request.setAttribute("email", signedInUser.email);
    		request.getRequestDispatcher("userPage.jsp").forward(request, response);
    	}catch(Exception e) {
    		System.out.println(e.getMessage());
    		response.getWriter().println("Error : "+e.getMessage());
    	}
    	
    }
}