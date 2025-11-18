package com.nit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.model.EmailRequest;
import com.nit.service.EmailService;

import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class MailController {

	@Autowired
	private EmailService emailService;
	
	@PostMapping("/sendmail")
	public String sendEmail(@RequestBody EmailRequest emailRequest) {		
		return emailService.sendMail(emailRequest);
	}
	
	
}
