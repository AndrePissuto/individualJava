package br.com.musiclib.model;

public record Musica(long id, String titulo, int duracaoSegundos, int faixa, Genero genero, long albumId) {
    public Musica {
        if (titulo == null || titulo.isBlank() || duracaoSegundos <= 0 || faixa <= 0 || genero == null)
            throw new IllegalArgumentException("Dados da música inválidos.");
    }
    public String duracaoFormatada() { return String.format("%d:%02d", duracaoSegundos / 60, duracaoSegundos % 60); }
}
