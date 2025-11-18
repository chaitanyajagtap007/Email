package com.nit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.nit.model.EmailRequest;

@Service
public class EmailService {

	@Autowired
	private JavaMailSender mailSender;
	
	
	public String sendMail(EmailRequest emailRequest) {
		
		try {
			
			SimpleMailMessage message = new SimpleMailMessage();
			message.setTo(emailRequest.getTo());
			message.setSubject(emailRequest.getSubject());
			message.setText(emailRequest.getMessage());
			
			mailSender.send(message);
			
			return "Email send successfully to : "+emailRequest.getTo();
			
		}catch (Exception e) {
			e.printStackTrace();
			return "Failed to send Mail "+e.getMessage();
		}
	}
}
