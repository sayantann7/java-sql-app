package com.handler;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.services.*;

@WebServlet("/createEntry")
public class CreateEntry extends HttpServlet {
    protected void doPost(HttpServletRequest request,
    					 HttpServletResponse response)
    					 throws IOException {
    	String userid = "";
    	Cookie cookies[] = request.getCookies();
		for(Cookie c : cookies) {
			if(c.getName().equals("userid"))
				userid = c.getValue();
		}
    	String entryID = request.getParameter("entryID");
    	String title = request.getParameter("title");
    	String content = request.getParameter("content");
    	
    	response.setContentType("text/html");
    	try {
    		JournalEntry newEntry = JournalEntry.createEntry(entryID, userid, title, content);
    		System.out.println("New Entry : ");
    		newEntry.displaySingleEntry();
    		response.sendRedirect("/WebApp/userpage");
    	}catch(Exception e) {
    		System.out.println(e.getMessage());
    		response.getWriter().println("Error : "+e.getMessage());
    	}
    	
    }
}