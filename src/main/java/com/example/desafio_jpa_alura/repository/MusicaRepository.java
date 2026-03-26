package com.example.desafio_jpa_alura.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.desafio_jpa_alura.model.Artista;
import com.example.desafio_jpa_alura.model.Musica;

public interface MusicaRepository extends JpaRepository<Musica, Long> {
}
