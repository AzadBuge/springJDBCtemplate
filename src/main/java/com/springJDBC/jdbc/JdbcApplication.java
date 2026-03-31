package com.springJDBC.jdbc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.springJDBC.jdbc.model.Alien;
import com.springJDBC.jdbc.repo.AlienRepo;

@SpringBootApplication
public class JdbcApplication {

	public static void main(String[] args) {
		ApplicationContext context ;
		context = SpringApplication.run(JdbcApplication.class, args);
		Alien alien = context.getBean(Alien.class);
		alien.setId(111);
		alien.setName("Amar");
		alien.setTech("Java");

		AlienRepo alienRepo = context.getBean(AlienRepo.class);
		alienRepo.save(alien);
		System.out.println(alien);
	}

}
