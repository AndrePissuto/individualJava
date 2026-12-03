# MusicLib

Aplicação Java CLI para cadastro, listagem e busca de artistas, álbuns e músicas. O projeto usa SQLite e demonstra herança com as subclasses `ArtistaSolo` e `Banda`, que possuem atributos específicos e são armazenadas na mesma tabela da classe base.

## Requisitos

- Java 17+
- Maven 3.8+

## Como executar

```bash
mvn clean compile
mvn exec:java
```

Na primeira execução, o arquivo `musiclib.db` é criado na raiz e o banco é inicializado automaticamente com [schema.sql](src/main/resources/schema.sql). O banco é ignorado pelo Git para não versionar dados locais.

## Funcionalidades

O menu permite:

1. Cadastrar artista solo (com instrumento principal e gravadora)
2. Cadastrar banda (com número de integrantes e estilo)
3. Cadastrar álbum relacionado a um artista
4. Cadastrar música relacionada a um álbum
5. Listar artistas, álbuns ou músicas
6. Buscar músicas por título, gênero ou artista

As operações de cadastro e busca usam `PreparedStatement`, e as chaves estrangeiras são validadas pelo SQLite.

## Modelo de domínio

- `Artista` é a classe base abstrata.
- `ArtistaSolo` adiciona `instrumentoPrincipal` e `gravadora`.
- `Banda` adiciona `numeroIntegrantes` e `estiloMusical`.
- `Album` pertence a um artista e contém várias músicas.
- `Musica` possui gênero (`Genero`), duração e faixa do álbum.

## Diagrama de classes

O diagrama final também está disponível em [docs/diagrama-classes.md](docs/diagrama-classes.md). Ele está incorporado abaixo e pode ser visualizado diretamente no GitHub:

```mermaid
classDiagram
    class Artista {
        <<abstract>>
        -long id
        -String nome
        -int anoInicio
        +descricaoTipo() String
    }
    class ArtistaSolo {
        -String instrumentoPrincipal
        -String gravadora
        +descricaoTipo() String
    }
    class Banda {
        -int numeroIntegrantes
        -String estiloMusical
        +descricaoTipo() String
    }
    class Album {
        -long id
        -String titulo
        -int anoLancamento
        -long artistaId
    }
    class Musica {
        -long id
        -String titulo
        -int duracaoSegundos
        -int faixa
        -Genero genero
        -long albumId
    }
    class Genero {
        <<enumeration>>
        POP
        ROCK
        MPB
        SAMBA
        JAZZ
        RAP
        ELETRONICA
        OUTRO
    }
    Artista <|-- ArtistaSolo
    Artista <|-- Banda
    Artista "1" --> "0..*" Album : possui
    Album "1" --> "0..*" Musica : contem
    Musica --> Genero : usa
```
