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
    		request.setAttribute("userid", signedUpUser.userID);
    		request.setAttribute("name", signedUpUser.name);
    		request.setAttribute("email", signedUpUser.email);
    		request.getRequestDispatcher("userPage.jsp").forward(request, response);
    	}catch(Exception e) {
    		System.out.println(e.getMessage());
    		response.getWriter().println("Error : "+e.getMessage());
    	}
    	
    }
}