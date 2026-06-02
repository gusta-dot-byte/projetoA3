# Projeto A3 - Gestao de Usuarios, Projetos e Equipes

Sistema desktop desenvolvido em Java para centralizar o cadastro e o acompanhamento de usuarios, projetos e equipes. O projeto utiliza interface grafica com Java Swing, banco de dados SQLite e uma organizacao em camadas seguindo a ideia de MVC com DAO.

Esta versao tambem reforca o uso de orientacao a objetos com classes de dominio, heranca, composicao, encapsulamento e regras de negocio dentro dos modelos.

## Objetivo

O objetivo do Projeto A3 e oferecer uma aplicacao simples e local para organizar informacoes que normalmente ficam espalhadas em pequenos times, contextos academicos ou ambientes internos.

Com o sistema, e possivel cadastrar usuarios, registrar projetos, definir responsaveis e montar equipes vinculadas a pessoas e projetos. Isso ajuda a melhorar a rastreabilidade, reduzir retrabalho e facilitar o acompanhamento das responsabilidades.

## Requisitos

Para executar o projeto, e necessario ter:

- Java JDK instalado.
- IntelliJ IDEA ou outra IDE Java.
- SQLite JDBC Driver `sqlite-jdbc-3.45.1.0.jar`.
- SLF4J API `slf4j-api-1.7.36.jar`.
- SLF4J Simple `slf4j-simple-1.7.36.jar`.

Os arquivos `.jar` ja estao na pasta `lib/` e configurados no modulo do IntelliJ.

## Estrutura Do Projeto

```text
Main.java
br/com/gestao/
  app/          Inicializacao da aplicacao
  controller/   Controle das acoes da interface
  dao/          Acesso e persistencia dos dados
  database/     Conexao e criacao das tabelas SQLite
  model/        Classes de dominio e regras de negocio
  view/         Interface grafica Swing

docs/
  ORIENTACAO_OO.md
  DIAGRAMA_CLASSES.md
```

## Instrucoes De Execucao

### Executando Pelo IntelliJ IDEA

1. Abra o projeto no IntelliJ IDEA.
2. Configure o JDK do projeto.
3. Verifique se a pasta `lib/` esta carregada como biblioteca do modulo.
4. Marque a raiz do projeto como `Sources Root`, caso a IDE nao faca isso automaticamente.
5. Execute a classe:

```text
Main.java
```

ou diretamente:

```text
br.com.gestao.app.Main
```

Ao iniciar, o sistema cria ou atualiza automaticamente as tabelas no banco `projetoA3.db`.

### Executando Pelo Terminal

No Windows PowerShell, estando na raiz do projeto, compile os arquivos:

```powershell
$classpath = ".;lib\sqlite-jdbc-3.45.1.0.jar;lib\slf4j-api-1.7.36.jar;lib\slf4j-simple-1.7.36.jar"
javac -cp $classpath -d out (Get-ChildItem -Recurse -Filter *.java).FullName
```

Depois execute:

```powershell
$classpath = ".;out;lib\sqlite-jdbc-3.45.1.0.jar;lib\slf4j-api-1.7.36.jar;lib\slf4j-simple-1.7.36.jar"
java -cp $classpath Main
```

Se os arquivos `.jar` estiverem em outro local, ajuste os caminhos no classpath.

## Funcionalidades

## Orientacao A Objetos

O projeto possui classes especificas para representar regras e dados do dominio:

- `Pessoa`: classe abstrata com atributos comuns.
- `Usuario`: herda de `Pessoa` e possui um `Perfil`.
- `Cpf`: objeto de valor que valida e formata CPF.
- `Perfil`: define permissoes como poder gerenciar projeto.
- `StatusProjeto`: centraliza os status validos.
- `Projeto`: possui gerente, datas, status e validacoes.
- `Equipe`: possui membros e projetos e controla seus vinculos.

Mais detalhes estao em `docs/ORIENTACAO_OO.md` e o diagrama esta em `docs/DIAGRAMA_CLASSES.md`.

### Cadastro De Usuarios

- Cadastro de usuarios com nome completo, CPF e perfil.
- Perfis disponiveis:
  - Administrador
  - Gerente
  - Colaborador
- Validacao de CPF com 11 numeros.
- Listagem dos usuarios cadastrados.
- Atualizacao da tabela de usuarios pela interface.

### Cadastro De Projetos

- Cadastro de projetos com:
  - Nome
  - Descricao
  - Data de inicio
  - Data de termino prevista
  - Status
  - Gerente responsavel
- Status disponiveis:
  - Planejado
  - Em andamento
  - Concluido
  - Cancelado
- Validacao do formato das datas.
- Validacao para impedir data de termino anterior a data de inicio.
- Vinculo do projeto a um usuario com perfil de gerente.
- Listagem dos projetos cadastrados.

### Cadastro De Equipes

- Cadastro de equipes com nome e descricao.
- Selecao de membros vinculados a equipe.
- Vinculo de uma equipe a um ou mais projetos.
- Listagem das equipes cadastradas.
- Visualizacao resumida dos membros e projetos relacionados a cada equipe.

### Persistencia De Dados

- Banco de dados local SQLite.
- Criacao automatica das tabelas, caso ainda nao existam.
- Uso de chaves estrangeiras para manter relacoes entre usuarios, projetos e equipes.
- Estrutura com DAOs para separar a logica de acesso ao banco.

## Tecnologias Utilizadas

- Java
- Java Swing
- SQLite
- JDBC
- Orientacao a Objetos
- Padrao MVC
- DAO

## Banco De Dados

O sistema utiliza o arquivo `projetoA3.db` na raiz do projeto. As principais tabelas sao:

- `usuarios`
- `projetos`
- `equipes`
- `equipe_membros`
- `equipe_projetos`

Essas tabelas permitem armazenar usuarios, projetos, equipes e os vinculos entre membros e projetos.

## Possiveis Melhorias Futuras

- Tela de login.
- Controle de permissoes por perfil.
- Edicao e exclusao de registros.
- Filtros e campo de busca.
- Relatorios de usuarios, projetos e equipes.
- Exportacao de dados.
- Indicadores de andamento dos projetos.

## Autor

Projeto desenvolvido para a atividade academica A3.
