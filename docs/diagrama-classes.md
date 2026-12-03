# Diagrama de classes — MusicLib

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
