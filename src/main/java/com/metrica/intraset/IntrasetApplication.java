package com.metrica.intraset;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.metrica.intraset.credentials.model.UserCredentials;
import com.metrica.intraset.credentials.repositories.UserCredentialsRepository;

@SpringBootApplication
public class IntrasetApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(IntrasetApplication.class, args);
		UserCredentialsRepository repo = context.getBean(UserCredentialsRepository.class);
	
		
	}

}
