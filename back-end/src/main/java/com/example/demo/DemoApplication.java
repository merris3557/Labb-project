package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.demo.User.User;
import com.example.demo.User.UserRepository;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);

	}

	@Bean
	CommandLineRunner initDatabase(UserRepository repository, PasswordEncoder encoder) {
		return args -> {
			if (repository.findByEmail("test@test.com").isEmpty()) {
				User testUser = new User();
				testUser.setName("Andy");
				testUser.setEmail("test@test.com");
				testUser.setPassword(encoder.encode("123456")); // 加密密碼
				repository.save(testUser);
				System.out.println("測試帳號已建立！");
			}
		};
	}

}
