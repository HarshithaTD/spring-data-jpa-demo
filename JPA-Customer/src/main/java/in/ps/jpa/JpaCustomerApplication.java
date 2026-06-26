package in.ps.jpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class JpaCustomerApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context=SpringApplication.run(JpaCustomerApplication.class, args);

	}

}
