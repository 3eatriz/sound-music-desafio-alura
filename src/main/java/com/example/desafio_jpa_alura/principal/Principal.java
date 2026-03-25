package com.example.desafio_jpa_alura.principal;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.desafio_jpa_alura.model.Artista;
import com.example.desafio_jpa_alura.model.TipoDoArtista;
import com.example.desafio_jpa_alura.repository.ArtistaRepository;

public class Principal {
    private Scanner scanner = new Scanner(System.in);

    @Autowired
    private ArtistaRepository artistaRepository;

    public Principal(ArtistaRepository artistaRepository) {
        this.artistaRepository = artistaRepository;
    }

    public void menu() {
        var opcao = -1;
        while (opcao != 0) {
            var menu = """
                    *** Screen Sound Músicas ***

                    1 - Cadastrar artistas
                    2 - Cadastrar músicas
                    3 - Listar músicas
                    4 - Buscar músicas por artista
                    5 - Pesquisar dados sobre um artista

                    0 - Sair

                    Digite a opção desejada:""";

            System.out.println(menu);
            opcao = scanner.nextInt();
            scanner.nextLine(); // Consumir a quebra de linha

            switch (opcao) {
                case 1:
                    cadastrarArtistas();
                    break;
                case 2:
                    cadastrarMusicas();
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    private void cadastrarMusicas() {
        System.out.println("*** Cadastrar músicas ***");
        do {
            System.out.println("Digite o nome da música:");
            var nome = scanner.nextLine();
            System.out.println("Digite o album da música:");
            var tipo = scanner.nextLine();
            var artista = new Artista(nome, TipoDoArtista.fromString(tipo));
            artistaRepository.save(artista);
            System.out.println("Música cadastrada com sucesso!");
            System.out.println("Deseja cadastrar outra música? (S/N)");
            var resposta = scanner.nextLine();
            if (!resposta.equalsIgnoreCase("S")) {
                System.out.println("Saindo do cadastro de músicas...");
                break;
            }
        } while (true);
    }

    private void cadastrarArtistas() {
        System.out.println("*** Cadastrar artistas ***");
        do {
            System.out.println("Digite o nome do artista:");
            var nome = scanner.nextLine();
            System.out.println("Digite o tipo do artista (SOLO, BANDA, DUPLA):");
            var tipo = scanner.nextLine();
            var artista = new Artista(nome, TipoDoArtista.fromString(tipo));
            artistaRepository.save(artista);
            System.out.println("Artista cadastrado com sucesso!");
            System.out.println("Deseja cadastrar outro artista? (S/N)");
            var resposta = scanner.nextLine();
            if (!resposta.equalsIgnoreCase("S")) {
                System.out.println("Saindo do cadastro de artistas...");
                break;
            }
        } while (true);
    }

}
