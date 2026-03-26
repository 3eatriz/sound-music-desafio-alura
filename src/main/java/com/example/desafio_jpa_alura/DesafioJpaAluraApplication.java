package com.example.desafio_jpa_alura;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.desafio_jpa_alura.principal.Principal;
import com.example.desafio_jpa_alura.repository.ArtistaRepository;
import com.example.desafio_jpa_alura.repository.MusicaRepository;

@SpringBootApplication
public class DesafioJpaAluraApplication implements CommandLineRunner {

	@Autowired
	private ArtistaRepository artistaRepository;
	@Autowired
	private MusicaRepository musicaRepository;


	public static void main(String[] args) {
		SpringApplication.run(DesafioJpaAluraApplication.class, args);
	}


	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal(artistaRepository, musicaRepository);
		principal.menu();
	}

}
