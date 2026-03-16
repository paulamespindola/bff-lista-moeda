package br.com.bff_lista_moeda;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class BffListaMoedaApplication {

	public static void main(String[] args) {
		SpringApplication.run(BffListaMoedaApplication.class, args);
	}

}
