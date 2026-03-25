package com.example.desafio_jpa_alura.model;

public enum TipoDoArtista {
    SOLO("Solo"),
    BANDA("Banda"),
    DUPLA("Dupla");

    private String tipoDoArtista;

    TipoDoArtista(String tipoDoArtista) {
        this.tipoDoArtista = tipoDoArtista;
    }

    public static TipoDoArtista fromString(String text) {
        for (TipoDoArtista tipo : TipoDoArtista.values()) {
            if (tipo.tipoDoArtista.equalsIgnoreCase(text)) {
                return tipo;
            }
        }
        throw new IllegalArgumentException("Nenhum tipo de artista encontrado.");
    }

    
}
