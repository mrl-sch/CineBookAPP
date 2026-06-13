package mrl_sch.WebAppCinebook;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class WebAppCinebookApplication {

	public static void main(String[] args) {
		SpringApplication.run(WebAppCinebookApplication.class, args);
	}

}
