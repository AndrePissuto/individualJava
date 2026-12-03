package br.com.musiclib.model;

public abstract class Artista {
    private long id;
    private final String nome;
    private final int anoInicio;

    protected Artista(String nome, int anoInicio) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome do artista é obrigatório.");
        if (anoInicio < 0) throw new IllegalArgumentException("Ano inválido.");
        this.nome = nome.trim();
        this.anoInicio = anoInicio;
    }

    public long getId() { return id; }
    public void definirId(long id) { this.id = id; }
    public String getNome() { return nome; }
    public int getAnoInicio() { return anoInicio; }
    public abstract String getTipo();
    public abstract String getDetalhes();
}
