package com.handler;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;

import com.services.*;

@WebServlet("/searchEntry")
public class SearchEntry extends HttpServlet {
	
	protected void doGet(HttpServletRequest request,
						 HttpServletResponse response)
						 throws IOException, ServletException {
		request.getRequestDispatcher("searchEntry.jsp").forward(request, response);
	}
	
    protected void doPost(HttpServletRequest request,
    					 HttpServletResponse response)
    					 throws IOException {
    	String query = request.getParameter("query");
    	
    	response.setContentType("text/html");
    	try {
    		JournalEntry searchResult = JournalEntry.fetchbyID(query);
    		request.setAttribute("searchResult", searchResult);
    		request.getRequestDispatcher("searchEntry.jsp").forward(request, response);
    	}catch(Exception e) {
    		System.out.println(e.getMessage());
    		response.getWriter().println("Error : "+e.getMessage());
    	}
    	
    }
}