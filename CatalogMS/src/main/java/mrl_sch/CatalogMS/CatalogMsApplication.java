package mrl_sch.CatalogMS;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class CatalogMsApplication {

	public static void main(String[] args) {
		SpringApplication.run(CatalogMsApplication.class, args);
	}

}
