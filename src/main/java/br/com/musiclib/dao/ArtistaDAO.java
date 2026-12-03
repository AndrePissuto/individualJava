package br.com.musiclib.dao;

import br.com.musiclib.model.*;
import java.sql.*;
import java.util.*;

public class ArtistaDAO {
    public long inserir(Artista artista) throws SQLException {
        String sql = "INSERT INTO artista(nome, ano_inicio, tipo, instrumento_principal, gravadora, numero_integrantes, estilo_musical) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection c = Database.conectar(); PreparedStatement p = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            p.setString(1, artista.getNome()); p.setInt(2, artista.getAnoInicio()); p.setString(3, artista.getTipo());
            if (artista instanceof ArtistaSolo solo) {
                p.setString(4, solo.getInstrumentoPrincipal()); p.setString(5, solo.getGravadora()); p.setNull(6, Types.INTEGER); p.setNull(7, Types.VARCHAR);
            } else if (artista instanceof Banda banda) {
                p.setNull(4, Types.VARCHAR); p.setNull(5, Types.VARCHAR); p.setInt(6, banda.getNumeroIntegrantes()); p.setString(7, banda.getEstiloMusical());
            }
            p.executeUpdate();
            try (ResultSet r = p.getGeneratedKeys()) { r.next(); artista.definirId(r.getLong(1)); return artista.getId(); }
        }
    }

    public List<Artista> listar() throws SQLException {
        List<Artista> resultado = new ArrayList<>();
        try (Connection c = Database.conectar(); PreparedStatement p = c.prepareStatement("SELECT * FROM artista ORDER BY nome"); ResultSet r = p.executeQuery()) {
            while (r.next()) resultado.add(mapear(r));
        }
        return resultado;
    }

    public Optional<Artista> buscarPorId(long id) throws SQLException {
        try (Connection c = Database.conectar(); PreparedStatement p = c.prepareStatement("SELECT * FROM artista WHERE id = ?")) {
            p.setLong(1, id);
            try (ResultSet r = p.executeQuery()) { return r.next() ? Optional.of(mapear(r)) : Optional.empty(); }
        }
    }

    private Artista mapear(ResultSet r) throws SQLException {
        Artista a = "SOLO".equals(r.getString("tipo"))
            ? new ArtistaSolo(r.getString("nome"), r.getInt("ano_inicio"), r.getString("instrumento_principal"), r.getString("gravadora"))
            : new Banda(r.getString("nome"), r.getInt("ano_inicio"), r.getInt("numero_integrantes"), r.getString("estilo_musical"));
        a.definirId(r.getLong("id"));
        return a;
    }
}
