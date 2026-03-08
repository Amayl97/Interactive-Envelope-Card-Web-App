public package com.eid.controller;

import com.eid.model.Greetings;
import com.eid.repositry.GreetingRepository;
import com.eid.service.GreetingService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/card/*")
public class shareGreetingController extends HttpServlet {

    private static final long serialVersionUID = 1L;
	private GreetingService service;

    @Override
    public void init() {
        service = new GreetingService(new GreetingRepository());
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Extract UUID from URL
        String pathInfo = request.getPathInfo(); // /uuid
        if (pathInfo == null || pathInfo.equals("/")) {
            response.getWriter().println("Invalid link");
            return;
        }

        String uuid = pathInfo.substring(1);

        // Fetch greeting from DB
        Greetings greeting = service.getGreetingByLink(uuid);

        if (greeting != null) {

            // Rebuild full link again
            String fullLink = request.getContextPath() + "/card/" + uuid;

            request.setAttribute("greeting", greeting);
            request.setAttribute("fullLink", fullLink);

            request.getRequestDispatcher("/card.jsp")
                   .forward(request, response);
        } else {
            response.getWriter().println("Greeting not found");
        }
    }
} {
    
}
