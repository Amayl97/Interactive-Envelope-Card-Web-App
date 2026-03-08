
package com.eid.controller;

import java.io.IOException;

import com.eid.model.*;
import com.eid.repositry.*;
import com.eid.service.*;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/createGreeting")
public class GreetingController extends HttpServlet{
    
	private GreetingService service;
	
	@Override
	public void init() throws ServletException{
		GreetingRepository repo = new GreetingRepository();
		 service = new GreetingService(repo); 
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		  //Get input from form
		String sender = req.getParameter("sender");
		String receiver = req.getParameter("receiver");
		String message = req.getParameter("message");
		
		//Call service to create greeting card
		Greetings greeting = service.createGreetings(sender, receiver, message);
		// 3️⃣ Build full link dynamically
		String fullLink = req.getContextPath() + "/card/" + greeting.getShareableLink();
		
		// 4️⃣ Send data to JSP
		req.setAttribute("greeting", greeting);
		req.setAttribute("fullLink", fullLink);

		// 5️⃣ Forward to greeting.jsp
		req.getRequestDispatcher("card.jsp").forward(req, res);
		
	
	}
}