package com.bibliotecausuariosms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class BibliotecaUsuariosMsApplication {

	public static void main(String[] args) {
		SpringApplication.run(BibliotecaUsuariosMsApplication.class, args);
	}

}
