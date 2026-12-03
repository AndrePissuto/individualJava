package br.com.musiclib.cli;

import br.com.musiclib.dao.*;
import br.com.musiclib.model.*;
import java.sql.SQLException;
import java.util.*;

public class Menu {
    private final Scanner scanner = new Scanner(System.in);
    private final ArtistaDAO artistaDAO = new ArtistaDAO();
    private final AlbumDAO albumDAO = new AlbumDAO();
    private final MusicaDAO musicaDAO = new MusicaDAO();

    public void executar() {
        boolean continuar = true;
        while (continuar) {
            System.out.println("\n=== MUSICLIB ===");
            System.out.println("1. Cadastrar artista solo\n2. Cadastrar banda\n3. Cadastrar álbum\n4. Cadastrar música\n5. Listar artistas\n6. Listar álbuns\n7. Buscar músicas\n0. Sair");
            String opcao = ler("Escolha: ");
            try {
                switch (opcao) {
                    case "1" -> cadastrarSolo(); case "2" -> cadastrarBanda(); case "3" -> cadastrarAlbum(); case "4" -> cadastrarMusica();
                    case "5" -> listarArtistas(); case "6" -> listarAlbuns(); case "7" -> buscarMusicas(); case "0" -> continuar = false;
                    default -> System.out.println("Opção inválida.");
                }
            } catch (SQLException | IllegalArgumentException e) { System.out.println("Não foi possível concluir: " + e.getMessage()); }
        }
        System.out.println("Até mais!");
    }

    private void cadastrarSolo() throws SQLException {
        ArtistaSolo a = new ArtistaSolo(lerObrigatorio("Nome: "), lerInt("Ano de início: "), lerObrigatorio("Instrumento principal: "), lerObrigatorio("Gravadora: "));
        System.out.println("Artista salvo com ID " + artistaDAO.inserir(a));
    }
    private void cadastrarBanda() throws SQLException {
        Banda b = new Banda(lerObrigatorio("Nome: "), lerInt("Ano de início: "), lerInt("Número de integrantes: "), lerObrigatorio("Estilo musical: "));
        System.out.println("Banda salva com ID " + artistaDAO.inserir(b));
    }
    private void cadastrarAlbum() throws SQLException {
        listarArtistas();
        Album a = new Album(0, lerObrigatorio("Título: "), lerInt("Ano de lançamento: "), lerLong("ID do artista: "));
        if (artistaDAO.buscarPorId(a.artistaId()).isEmpty()) throw new IllegalArgumentException("Artista não encontrado.");
        System.out.println("Álbum salvo com ID " + albumDAO.inserir(a));
    }
    private void cadastrarMusica() throws SQLException {
        listarAlbuns();
        Genero genero;
        try { genero = Genero.valueOf(lerObrigatorio("Gênero (" + String.join(", ", nomesGeneros()) + "): ").toUpperCase(Locale.ROOT)); }
        catch (IllegalArgumentException e) { throw new IllegalArgumentException("Gênero inválido."); }
        Musica m = new Musica(0, lerObrigatorio("Título: "), lerInt("Duração em segundos: "), lerInt("Número da faixa: "), genero, lerLong("ID do álbum: "));
        System.out.println("Música salva com ID " + musicaDAO.inserir(m));
    }
    private void listarArtistas() throws SQLException {
        System.out.println("\n--- ARTISTAS ---");
        artistaDAO.listar().forEach(a -> System.out.println("#" + a.getId() + " | " + a.getNome() + " (" + a.getAnoInicio() + ") | " + a.getTipo() + " | " + a.getDetalhes()));
    }
    private void listarAlbuns() throws SQLException {
        System.out.println("\n--- ÁLBUNS ---");
        albumDAO.listar().forEach(System.out::println);
    }
    private void buscarMusicas() throws SQLException {
        String termo = lerObrigatorio("Buscar por título, gênero ou artista: ");
        List<String> resultados = musicaDAO.buscar(termo);
        System.out.println("\n--- RESULTADOS (" + resultados.size() + ") ---"); resultados.forEach(System.out::println);
    }
    private String ler(String texto) { System.out.print(texto); return scanner.nextLine().trim(); }
    private String lerObrigatorio(String texto) { String valor; do { valor = ler(texto); if (valor.isBlank()) System.out.println("Preencha este campo."); } while (valor.isBlank()); return valor; }
    private int lerInt(String texto) { try { return Integer.parseInt(ler(texto)); } catch (NumberFormatException e) { throw new IllegalArgumentException("Digite um número inteiro."); } }
    private long lerLong(String texto) { try { return Long.parseLong(ler(texto)); } catch (NumberFormatException e) { throw new IllegalArgumentException("Digite um ID válido."); } }
    private String[] nomesGeneros() { return Arrays.stream(Genero.values()).map(Enum::name).toArray(String[]::new); }
}
