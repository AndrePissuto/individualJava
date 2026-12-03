package br.com.musiclib;

import br.com.musiclib.cli.Menu;
import br.com.musiclib.dao.Database;

public class Main {
    public static void main(String[] args) {
        try {
            Database.inicializar();
            new Menu().executar();
        } catch (Exception e) {
            System.err.println("Erro ao iniciar o MusicLib: " + e.getMessage());
            System.exit(1);
        }
    }
}
