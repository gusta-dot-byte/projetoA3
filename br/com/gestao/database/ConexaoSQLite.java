package br.com.gestao.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexaoSQLite {
    private static final String URL_BANCO = "jdbc:sqlite:projetoA3.db";

    private ConexaoSQLite() {
    }

    public static Connection conectar() {
        try {
            Class.forName("org.sqlite.JDBC");
            Connection conn = DriverManager.getConnection(URL_BANCO);
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("PRAGMA foreign_keys = ON");
            }
            return conn;
        } catch (Exception e) {
            System.out.println("Erro na conexao com o banco: " + e.getMessage());
            return null;
        }
    }

    public static boolean inicializarBanco() {
        try (Connection conn = conectar()) {
            if (conn == null) {
                System.err.println("Nao foi possivel inicializar o banco.");
                return false;
            }

            criarEstruturas(conn);
            migrarProjetos(conn);
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao criar a tabela: " + e.getMessage());
            return false;
        }
    }

    private static void criarEstruturas(Connection conn) throws SQLException {
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS usuarios (" +
                    "cpf TEXT PRIMARY KEY, " +
                    "nome TEXT NOT NULL, " +
                    "perfil TEXT NOT NULL);");
            stmt.execute("CREATE TABLE IF NOT EXISTS projetos (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "nome TEXT NOT NULL, " +
                    "descricao TEXT NOT NULL DEFAULT 'Sem descricao', " +
                    "data_inicio TEXT NOT NULL DEFAULT '2026-01-01', " +
                    "data_termino_prevista TEXT NOT NULL DEFAULT '2026-01-01', " +
                    "status TEXT NOT NULL, " +
                    "gerente_cpf TEXT NOT NULL, " +
                    "FOREIGN KEY (gerente_cpf) REFERENCES usuarios(cpf));");
            stmt.execute("CREATE TABLE IF NOT EXISTS equipes (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "nome TEXT NOT NULL, " +
                    "descricao TEXT NOT NULL);");
            stmt.execute("CREATE TABLE IF NOT EXISTS equipe_membros (" +
                    "equipe_id INTEGER NOT NULL, " +
                    "usuario_cpf TEXT NOT NULL, " +
                    "PRIMARY KEY (equipe_id, usuario_cpf), " +
                    "FOREIGN KEY (equipe_id) REFERENCES equipes(id) ON DELETE CASCADE, " +
                    "FOREIGN KEY (usuario_cpf) REFERENCES usuarios(cpf));");
            stmt.execute("CREATE TABLE IF NOT EXISTS equipe_projetos (" +
                    "equipe_id INTEGER NOT NULL, " +
                    "projeto_id INTEGER NOT NULL, " +
                    "PRIMARY KEY (equipe_id, projeto_id), " +
                    "FOREIGN KEY (equipe_id) REFERENCES equipes(id) ON DELETE CASCADE, " +
                    "FOREIGN KEY (projeto_id) REFERENCES projetos(id));");
        }
    }

    private static void migrarProjetos(Connection conn) throws SQLException {
        garantirColuna(conn, "projetos", "descricao", "TEXT NOT NULL DEFAULT 'Sem descricao'");
        garantirColuna(conn, "projetos", "data_inicio", "TEXT NOT NULL DEFAULT '2026-01-01'");
        garantirColuna(conn, "projetos", "data_termino_prevista", "TEXT NOT NULL DEFAULT '2026-01-01'");
    }

    private static void garantirColuna(Connection conn, String tabela, String coluna, String definicao) throws SQLException {
        if (colunaExiste(conn, tabela, coluna)) {
            return;
        }

        try (Statement stmt = conn.createStatement()) {
            stmt.execute("ALTER TABLE " + tabela + " ADD COLUMN " + coluna + " " + definicao);
        }
    }

    private static boolean colunaExiste(Connection conn, String tabela, String coluna) throws SQLException {
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("PRAGMA table_info(" + tabela + ")")) {
            while (rs.next()) {
                if (coluna.equalsIgnoreCase(rs.getString("name"))) {
                    return true;
                }
            }
        }
        return false;
    }
}
