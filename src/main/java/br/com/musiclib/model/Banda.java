package br.com.musiclib.model;

public class Banda extends Artista {
    private final int numeroIntegrantes;
    private final String estiloMusical;

    public Banda(String nome, int anoInicio, int numeroIntegrantes, String estiloMusical) {
        super(nome, anoInicio);
        if (numeroIntegrantes <= 0 || estiloMusical == null || estiloMusical.isBlank())
            throw new IllegalArgumentException("Número de integrantes e estilo são obrigatórios.");
        this.numeroIntegrantes = numeroIntegrantes;
        this.estiloMusical = estiloMusical.trim();
    }
    public int getNumeroIntegrantes() { return numeroIntegrantes; }
    public String getEstiloMusical() { return estiloMusical; }
    @Override public String getTipo() { return "BANDA"; }
    @Override public String getDetalhes() { return "Integrantes: " + numeroIntegrantes + " | Estilo: " + estiloMusical; }
}
