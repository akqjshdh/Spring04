package pack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Spring04Application {
	@GetMapping
	public String hello() {
		return "0950";
	}
	public static void main(String[] args) {
		SpringApplication.run(Spring04Application.class, args);
	}

}
