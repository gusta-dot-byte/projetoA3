# Diagrama De Classes

```mermaid
classDiagram
    class Pessoa {
        <<abstract>>
        -String nome
        -Cpf cpf
        +getNome() String
        +getCpf() String
        +getCpfFormatado() String
    }

    class Cpf {
        -String numero
        +getNumero() String
        +getFormatado() String
    }

    class Usuario {
        -Perfil perfil
        +getPerfil() String
        +getPerfilObjeto() Perfil
    }

    class Perfil {
        -String nome
        -String descricao
        +podeGerenciarProjeto() boolean
        +podeParticiparEquipe() boolean
    }

    class StatusProjeto {
        -String nome
        +getNome() String
    }

    class Projeto {
        -int id
        -String nome
        -String descricao
        -LocalDate dataInicio
        -LocalDate dataTerminoPrevista
        -StatusProjeto status
        -Usuario gerente
    }

    class Equipe {
        -int id
        -String nome
        -String descricao
        -List~Usuario~ membros
        -List~Projeto~ projetos
        +adicionarMembro(Usuario)
        +adicionarProjeto(Projeto)
    }

    class MainController {
        -MainFrame view
        -UsuarioDAO usuarioDAO
        -ProjetoDAO projetoDAO
        -EquipeDAO equipeDAO
    }

    Pessoa <|-- Usuario
    Pessoa *-- Cpf
    Usuario *-- Perfil
    Projeto *-- StatusProjeto
    Projeto --> Usuario : gerente
    Equipe o-- Usuario : membros
    Equipe o-- Projeto : projetos
    MainController --> UsuarioDAO
    MainController --> ProjetoDAO
    MainController --> EquipeDAO
```
