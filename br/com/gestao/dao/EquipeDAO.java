package br.com.gestao.dao;

import br.com.gestao.database.ConexaoSQLite;
import br.com.gestao.model.Equipe;
import br.com.gestao.model.Projeto;
import br.com.gestao.model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EquipeDAO {
    private final ProjetoDAO projetoDAO = new ProjetoDAO();

    public boolean salvar(Equipe equipe) throws SQLException {
        if (equipe == null) {
            throw new IllegalArgumentException("Equipe nao pode ser nula.");
        }

        try (Connection conn = ConexaoSQLite.conectar()) {
            if (conn == null) {
                throw new SQLException("Nao foi possivel abrir conexao com o banco.");
            }

            conn.setAutoCommit(false);
            try {
                int equipeId = inserirEquipe(conn, equipe);
                inserirMembros(conn, equipeId, equipe.getMembros());
                inserirProjetos(conn, equipeId, equipe.getProjetos());
                conn.commit();
                return true;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    public List<Equipe> listarTodos() throws SQLException {
        String sql = "SELECT id, nome, descricao FROM equipes ORDER BY nome";
        List<Equipe> equipes = new ArrayList<>();

        try (Connection conn = ConexaoSQLite.conectar()) {
            if (conn == null) {
                throw new SQLException("Nao foi possivel abrir conexao com o banco.");
            }

            try (PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    equipes.add(new Equipe(
                            id,
                            rs.getString("nome"),
                            rs.getString("descricao"),
                            listarMembros(conn, id),
                            projetoDAO.listarPorEquipe(id)
                    ));
                }
            }
        }

        return equipes;
    }

    private int inserirEquipe(Connection conn, Equipe equipe) throws SQLException {
        String sql = "INSERT INTO equipes (nome, descricao) VALUES (?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, equipe.getNome());
            stmt.setString(2, equipe.getDescricao());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        throw new SQLException("Nao foi possivel obter o id da equipe.");
    }

    private void inserirMembros(Connection conn, int equipeId, List<Usuario> membros) throws SQLException {
        String sql = "INSERT INTO equipe_membros (equipe_id, usuario_cpf) VALUES (?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            for (Usuario membro : membros) {
                stmt.setInt(1, equipeId);
                stmt.setString(2, membro.getCpf());
                stmt.addBatch();
            }
            stmt.executeBatch();
        }
    }

    private void inserirProjetos(Connection conn, int equipeId, List<Projeto> projetos) throws SQLException {
        String sql = "INSERT INTO equipe_projetos (equipe_id, projeto_id) VALUES (?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            for (Projeto projeto : projetos) {
                stmt.setInt(1, equipeId);
                stmt.setInt(2, projeto.getId());
                stmt.addBatch();
            }
            stmt.executeBatch();
        }
    }

    private List<Usuario> listarMembros(Connection conn, int equipeId) throws SQLException {
        String sql = "SELECT u.nome, u.cpf, u.perfil FROM usuarios u " +
                "INNER JOIN equipe_membros em ON em.usuario_cpf = u.cpf " +
                "WHERE em.equipe_id = ? ORDER BY u.nome";
        List<Usuario> membros = new ArrayList<>();

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, equipeId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    membros.add(new Usuario(
                            rs.getString("nome"),
                            rs.getString("cpf"),
                            rs.getString("perfil")
                    ));
                }
            }
        }

        return membros;
    }
}
