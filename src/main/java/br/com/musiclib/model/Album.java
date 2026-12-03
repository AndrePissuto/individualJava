package br.com.musiclib.model;

public record Album(long id, String titulo, int anoLancamento, long artistaId) {
    public Album {
        if (titulo == null || titulo.isBlank()) throw new IllegalArgumentException("Título é obrigatório.");
        if (anoLancamento < 0) throw new IllegalArgumentException("Ano inválido.");
    }
}
