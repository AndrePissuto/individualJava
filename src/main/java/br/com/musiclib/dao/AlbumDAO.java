package br.com.musiclib.dao;

import br.com.musiclib.model.Album;
import java.sql.*;
import java.util.*;

public class AlbumDAO {
    public long inserir(Album album) throws SQLException {
        try (Connection c = Database.conectar(); PreparedStatement p = c.prepareStatement("INSERT INTO album(titulo, ano_lancamento, artista_id) VALUES (?, ?, ?)", Statement.RETURN_GENERATED_KEYS)) {
            p.setString(1, album.titulo()); p.setInt(2, album.anoLancamento()); p.setLong(3, album.artistaId()); p.executeUpdate();
            try (ResultSet r = p.getGeneratedKeys()) { r.next(); return r.getLong(1); }
        }
    }
    public List<String> listar() throws SQLException {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT al.id, al.titulo, al.ano_lancamento, ar.nome FROM album al JOIN artista ar ON ar.id = al.artista_id ORDER BY al.ano_lancamento DESC, al.titulo";
        try (Connection c = Database.conectar(); PreparedStatement p = c.prepareStatement(sql); ResultSet r = p.executeQuery()) {
            while (r.next()) lista.add("#" + r.getLong("id") + " | " + r.getString("titulo") + " (" + r.getInt("ano_lancamento") + ") — " + r.getString("nome"));
        }
        return lista;
    }
}
