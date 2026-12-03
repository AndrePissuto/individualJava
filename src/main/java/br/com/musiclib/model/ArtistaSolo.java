package br.com.musiclib.model;

public class ArtistaSolo extends Artista {
    private final String instrumentoPrincipal;
    private final String gravadora;

    public ArtistaSolo(String nome, int anoInicio, String instrumentoPrincipal, String gravadora) {
        super(nome, anoInicio);
        if (instrumentoPrincipal == null || instrumentoPrincipal.isBlank() || gravadora == null || gravadora.isBlank())
            throw new IllegalArgumentException("Instrumento e gravadora são obrigatórios.");
        this.instrumentoPrincipal = instrumentoPrincipal.trim();
        this.gravadora = gravadora.trim();
    }
    public String getInstrumentoPrincipal() { return instrumentoPrincipal; }
    public String getGravadora() { return gravadora; }
    @Override public String getTipo() { return "SOLO"; }
    @Override public String getDetalhes() { return "Instrumento: " + instrumentoPrincipal + " | Gravadora: " + gravadora; }
}
