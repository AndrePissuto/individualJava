package br.com.musiclib.dao;

import br.com.musiclib.model.*;
import java.sql.*;
import java.util.*;

public class MusicaDAO {
    public long inserir(Musica musica) throws SQLException {
        try (Connection c = Database.conectar(); PreparedStatement p = c.prepareStatement("INSERT INTO musica(titulo, duracao_segundos, faixa, genero, album_id) VALUES (?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS)) {
            p.setString(1, musica.titulo()); p.setInt(2, musica.duracaoSegundos()); p.setInt(3, musica.faixa()); p.setString(4, musica.genero().name()); p.setLong(5, musica.albumId()); p.executeUpdate();
            try (ResultSet r = p.getGeneratedKeys()) { r.next(); return r.getLong(1); }
        }
    }
    public List<String> buscar(String termo) throws SQLException {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT m.id, m.titulo, m.duracao_segundos, m.faixa, m.genero, al.titulo album, ar.nome artista FROM musica m JOIN album al ON al.id=m.album_id JOIN artista ar ON ar.id=al.artista_id WHERE lower(m.titulo) LIKE lower(?) OR lower(m.genero) LIKE lower(?) OR lower(ar.nome) LIKE lower(?) ORDER BY m.titulo";
        try (Connection c = Database.conectar(); PreparedStatement p = c.prepareStatement(sql)) {
            String busca = "%" + termo + "%"; p.setString(1, busca); p.setString(2, busca); p.setString(3, busca);
            try (ResultSet r = p.executeQuery()) { while (r.next()) lista.add("#" + r.getLong("id") + " | " + r.getString("titulo") + " [" + r.getString("genero") + "] " + formatar(r.getInt("duracao_segundos")) + " — " + r.getString("artista") + " / " + r.getString("album")); }
        }
        return lista;
    }
    private String formatar(int segundos) { return String.format("%d:%02d", segundos / 60, segundos % 60); }
}
