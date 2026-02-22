package com.handler;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;

import com.services.*;

@WebServlet("/viewEntries")
public class FetchUserEntries extends HttpServlet {
    protected void doPost(HttpServletRequest request,
    					 HttpServletResponse response)
    					 throws IOException {
    	String userid = "";
    	Cookie cookies[] = request.getCookies();
		for(Cookie c : cookies) {
			if(c.getName().equals("userid"))
				userid = c.getValue();
		}
    	
    	response.setContentType("text/html");
    	try {
    		ArrayList<JournalEntry> entries = JournalEntry.fetchByUserID(userid);
    		request.setAttribute("entries", entries);
    		request.getRequestDispatcher("viewEntries.jsp").forward(request, response);
    	}catch(Exception e) {
    		System.out.println(e.getMessage());
    		response.getWriter().println("Error : "+e.getMessage());
    	}
    	
    }
}