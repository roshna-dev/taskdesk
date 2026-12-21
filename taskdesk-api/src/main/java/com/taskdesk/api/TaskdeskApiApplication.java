package com.taskdesk.api;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.taskdesk")
@EnableJpaRepositories(basePackages = "com.taskdesk.repository")
@EntityScan(basePackages = "com.taskdesk.model")
public class TaskdeskApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(TaskdeskApiApplication.class, args);
	}

}
