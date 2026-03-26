package com.example.desafio_jpa_alura.principal;

import java.util.Optional;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.desafio_jpa_alura.model.Artista;
import com.example.desafio_jpa_alura.model.Musica;
import com.example.desafio_jpa_alura.model.TipoDoArtista;
import com.example.desafio_jpa_alura.repository.ArtistaRepository;
import com.example.desafio_jpa_alura.repository.MusicaRepository;

public class Principal {
    private Scanner scanner = new Scanner(System.in);

    @Autowired
    private ArtistaRepository artistaRepository;
    @Autowired
    private MusicaRepository musicaRepository;

    public Principal(ArtistaRepository artistaRepository, MusicaRepository musicaRepository) {
        this.artistaRepository = artistaRepository;
        this.musicaRepository = musicaRepository;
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
                    break;
                case 3:
                    listarMusicas();
                    break;
                case 4:
                    buscarMusicasPorArtista();
                    break;
                case 5:
                    informacoesArtista();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    private void informacoesArtista() {
        System.out.println("*** Pesquisar dados sobre um artista ***");
        System.out.println("Digite o nome do artista:");
        var artistaNome = scanner.nextLine();
        Optional<Artista> artista = artistaRepository.findByNomeContainingIgnoreCase(artistaNome);
        if (artista.isPresent()) {
            var artistaEncontrado = artista.get();
            System.out.println("Artista encontrado: " + artistaEncontrado.getNome());
            System.out.println("Tipo: " + artistaEncontrado.getTipo());
            System.out.println("Músicas do artista:");
            artistaEncontrado.getMusicas().forEach(musica -> 
                System.out.println("Nome: " + musica.getNome() + " - Álbum: " + musica.getAlbum()));
        } else {
            System.out.println("Artista não encontrado.");
        }
    }

    private void buscarMusicasPorArtista() {
        System.out.println("*** Buscar músicas por artista ***");
        System.out.println("Digite o nome do artista:");
        var artistaNome = scanner.nextLine();
        Optional<Artista> artista = artistaRepository.findByNomeContainingIgnoreCase(artistaNome);
        if (artista.isPresent()) {
            var artistaEncontrado = artista.get();
            System.out.println("Artista encontrado: " + artistaEncontrado.getNome());
            System.out.println("Músicas do artista:");
            artistaEncontrado.getMusicas().forEach(musica -> 
                System.out.println("Nome: " + musica.getNome() + " - Álbum: " + musica.getAlbum()));
        } else {
            System.out.println("Artista não encontrado.");
        }
    }

    private void listarMusicas() {
        System.out.println("*** Listar músicas ***");
        var musicas = musicaRepository.findAll();
        if (musicas.isEmpty()) {
            System.out.println("Nenhuma música cadastrada.");
        } else {
            musicas.forEach(musica -> {
                System.out.println("Nome: " + musica.getNome());
                System.out.println("Album: " + musica.getAlbum());
                System.out.println("Artista: " + musica.getArtista().getNome());
                System.out.println("-------------------------");
            });
        }
    }

    private void cadastrarMusicas() {
        System.out.println("*** Cadastrar músicas ***");
        do {
            System.out.println("Digite o nome da música:");
            var nome = scanner.nextLine();
            System.out.println("Digite o album da música:");
            var album = scanner.nextLine();
            System.out.println("Digite o artista da música:");
            var artistaNome = scanner.nextLine();
            Optional<Artista> artista = artistaRepository.findByNomeContainingIgnoreCase(artistaNome);
            if (artista.isPresent()) {
                var musica = new Musica(nome, album, artista.get());
                musicaRepository.save(musica);
                System.out.println("Música cadastrada com sucesso!");
            } else {
                System.out.println("Artista não encontrado.");
            }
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
