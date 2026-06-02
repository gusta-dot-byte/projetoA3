# Orientacao OO Do Projeto A3

Este documento resume os pontos de orientacao a objetos implementados no sistema para responder ao feedback da avaliacao final.

## Classes Criadas

- `Pessoa`: classe abstrata com atributos comuns de pessoas, como nome e CPF.
- `Usuario`: representa uma pessoa cadastrada no sistema e herda de `Pessoa`.
- `Cpf`: objeto de valor responsavel por normalizar, formatar e validar o CPF.
- `Perfil`: representa o perfil do usuario e concentra regras como permissao para gerenciar projetos.
- `StatusProjeto`: representa os estados validos de um projeto.
- `Projeto`: representa um projeto com nome, descricao, datas, status e gerente responsavel.
- `Equipe`: representa uma equipe com nome, descricao, membros e projetos vinculados.
- `MainController`: coordena as acoes da tela e conversa com os DAOs.
- `UsuarioDAO`, `ProjetoDAO` e `EquipeDAO`: fazem a persistencia dos dados.

## Principios De OO Aplicados

### Encapsulamento

Os atributos das classes sao privados e acessados por metodos. As regras de validacao ficam dentro das proprias classes de dominio, por exemplo:

- `Cpf` valida se o numero informado e um CPF possivel.
- `Perfil` decide se um usuario pode gerenciar projetos.
- `Projeto` valida datas e gerente responsavel.
- `Equipe` controla a inclusao de membros e projetos.

### Heranca

A classe `Usuario` herda de `Pessoa`, reaproveitando atributos e comportamentos comuns como nome e CPF.

### Composicao

O projeto evita depender apenas de textos soltos. Um `Usuario` possui um `Perfil`, um `Projeto` possui um `StatusProjeto` e um gerente do tipo `Usuario`, e uma `Equipe` possui listas de `Usuario` e `Projeto`.

### Responsabilidade Unica

Cada classe tem uma funcao clara:

- Modelos cuidam das regras de negocio.
- DAOs cuidam do banco de dados.
- Controller cuida da ligacao entre tela, regras e persistencia.
- View cuida da interface Swing.

## Resultado Esperado

Com essas mudancas, o projeto passa a demonstrar melhor o uso de OO, possui mais classes de dominio, mais atributos relevantes e uma separacao mais clara entre interface, regra de negocio e acesso a dados.
