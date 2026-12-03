package br.com.musiclib.dao;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.*;

public final class Database {
    private static final String URL = "jdbc:sqlite:musiclib.db";
    private Database() {}

    public static Connection conectar() throws SQLException {
        Connection connection = DriverManager.getConnection(URL);
        try (Statement statement = connection.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON");
        }
        return connection;
    }

    public static void inicializar() throws Exception {
        String sql = Files.readString(Path.of("src/main/resources/schema.sql"), StandardCharsets.UTF_8);
        try (Connection connection = conectar(); Statement statement = connection.createStatement()) {
            for (String comando : sql.split(";")) {
                if (!comando.isBlank()) statement.execute(comando);
            }
        }
    }
}
