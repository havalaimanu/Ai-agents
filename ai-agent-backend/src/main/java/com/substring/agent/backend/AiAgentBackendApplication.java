package com.substring.agent.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AiAgentBackendApplication {
	public static void main(String[] args) {
		
		
	    String key = System.getenv("GROQ_API_KEY");

	    System.out.println("Groq API key available: "
	            + (key != null && !key.isBlank()));

	    System.out.println("Groq API key length: "
	            + (key == null ? 0 : key.length()));
	   

	    System.out.println("Key starts with gsk_: " + key.startsWith("gsk_"));
	    System.out.println("Key has surrounding spaces: " + !key.equals(key.trim()));
	    
		SpringApplication.run(AiAgentBackendApplication.class, args);
	}

}
