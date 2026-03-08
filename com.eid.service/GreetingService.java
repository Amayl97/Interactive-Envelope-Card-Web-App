package com.eid.service;

import com.eid.model.*;
import com.eid.repositry.*;
import java.util.UUID;

public class GreetingService {
	private GreetingRepository repository;
	
	public GreetingService(GreetingRepository repository) {
		this.repository = repository;
	}

	public Greetings createGreetings(String sender, String receiver, String message) {
		
		//validate input
		if(sender == null || sender.isEmpty() || receiver == null || receiver.isEmpty()) {
			sender = "Your Friend";  //So that card is generated even when user doesn't add name
			receiver = "noone";
		}
	
		// 1️⃣ Generate unique ID
        String uniqueId = UUID.randomUUID().toString();

        // 2️⃣ Build shareable link (IMPORTANT: replace project name)
        String link = "http://localhost:8080/shareGreetings/card/" + uniqueId;
		
		//Generate entity object
		Greetings greeting = new Greetings();
		greeting.setSenderName(sender);
		greeting.setReceiverName(receiver);
		greeting.setMessage(message);
		greeting.setShareableLink(link);
		
		// 🔥 IMPORTANT:
        // Store ONLY the UUID in DB (cleaner design)
        greeting.setShareableLink(uniqueId);

        // 4️⃣ Save to DB
        repository.saveGreeting(greeting);
		
		return greeting;

	}
	
	 public Greetings getGreetingByLink(String link) {
	        return repository.findByLink(link);
	    }
	
		
}
