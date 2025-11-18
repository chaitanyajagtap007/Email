package com.nit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.nit.model.EmailRequest;

@Component
public class EmailScheduler {

	@Autowired private EmailService emailService;
	

	@Scheduled(cron = "*/5 * * * * *")
	public void sendScheduledEmail() {
		System.out.println("Triggered scheduled email...");
		
		EmailRequest details = new EmailRequest();
		
		details.setTo("chaitanyajagtap531@gmail.com");
		details.setSubject("Send Mail Using Scheduling");
		details.setMessage("Hello CRJ! This is a scheduled email sent automatically every minutes.");
		
		String result = emailService.sendMail(details);
		
		System.out.println(result);
		
	}
	
}
