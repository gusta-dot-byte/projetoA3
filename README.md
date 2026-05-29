# Projeto A3 - Gestao de Usuarios, Projetos e Equipes

Sistema desktop desenvolvido em Java para centralizar o cadastro e o acompanhamento de usuarios, projetos e equipes. O projeto utiliza interface grafica com Java Swing, banco de dados SQLite e uma organizacao em camadas seguindo a ideia de MVC com DAO.

## Objetivo

O objetivo do Projeto A3 e oferecer uma aplicacao simples e local para organizar informacoes que normalmente ficam espalhadas em pequenos times, contextos academicos ou ambientes internos.

Com o sistema, e possivel cadastrar usuarios, registrar projetos, definir responsaveis e montar equipes vinculadas a pessoas e projetos. Isso ajuda a melhorar a rastreabilidade, reduzir retrabalho e facilitar o acompanhamento das responsabilidades.

## Requisitos

Para executar o projeto, e necessario ter:

- Java JDK instalado.
- IntelliJ IDEA ou outra IDE Java.
- SQLite JDBC Driver `sqlite-jdbc-3.45.1.0.jar`.
- FlatLaf `flatlaf-3.7.1.jar`.
- SLF4J API `slf4j-api-1.7.36.jar`.

O arquivo `slf4j-api-1.7.36.jar` ja esta na pasta `lib/`. Os arquivos `sqlite-jdbc` e `flatlaf` devem estar configurados como bibliotecas do projeto na IDE ou adicionados ao classpath na execucao manual.

## Estrutura Do Projeto

```text
src/
  Main.java
  br/com/gestao/
    app/          Inicializacao da aplicacao
    controller/   Controle das acoes da interface
    dao/          Acesso e persistencia dos dados
    database/     Conexao e criacao das tabelas SQLite
    model/        Classes de dominio
    view/         Interface grafica Swing

lib/
  slf4j-api-1.7.36.jar

docs/
  Materiais de apresentacao do projeto
```

## Instrucoes De Execucao

### Executando Pelo IntelliJ IDEA

1. Abra o projeto no IntelliJ IDEA.
2. Configure o JDK do projeto.
3. Adicione as bibliotecas externas:
   - `sqlite-jdbc-3.45.1.0.jar`
   - `flatlaf-3.7.1.jar`
   - `lib/slf4j-api-1.7.36.jar`
4. Marque a pasta `src` como `Sources Root`, caso a IDE nao faca isso automaticamente.
5. Execute a classe:

```text
src/Main.java
```

ou diretamente:

```text
br.com.gestao.app.Main
```

Ao iniciar, o sistema cria ou atualiza automaticamente as tabelas no banco `projetoA3.db`.

### Executando Pelo Terminal

No Windows PowerShell, estando na raiz do projeto, compile os arquivos:

```powershell
$classpath = ".;lib\slf4j-api-1.7.36.jar;$env:USERPROFILE\Downloads\sqlite-jdbc-3.45.1.0.jar;$env:USERPROFILE\Downloads\flatlaf-3.7.1.jar"
javac -cp $classpath -d out (Get-ChildItem -Recurse src\*.java).FullName
```

Depois execute:

```powershell
$classpath = ".;out;lib\slf4j-api-1.7.36.jar;$env:USERPROFILE\Downloads\sqlite-jdbc-3.45.1.0.jar;$env:USERPROFILE\Downloads\flatlaf-3.7.1.jar"
java -cp $classpath Main
```

Se os arquivos `.jar` estiverem em outro local, ajuste os caminhos no classpath.

## Funcionalidades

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
- FlatLaf
- SQLite
- JDBC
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
