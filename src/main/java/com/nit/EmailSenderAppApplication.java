package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.scheduling.annotation.EnableScheduling;

import com.nit.service.EmailScheduler;

@SpringBootApplication
@EnableScheduling
public class EmailSenderAppApplication {


	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(EmailSenderAppApplication.class, args);;
		EmailScheduler emailScheduler = context.getBean(EmailScheduler.class);
		emailScheduler.sendScheduledEmail();
	}

}
