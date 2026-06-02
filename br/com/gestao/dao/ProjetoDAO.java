package br.com.gestao.dao;

import br.com.gestao.database.ConexaoSQLite;
import br.com.gestao.model.Projeto;
import br.com.gestao.model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProjetoDAO {
    public boolean salvar(Projeto projeto) throws SQLException {
        if (projeto == null) {
            throw new IllegalArgumentException("Projeto nao pode ser nulo.");
        }

        String sql = "INSERT INTO projetos (nome, descricao, data_inicio, data_termino_prevista, status, gerente_cpf) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoSQLite.conectar()) {
            if (conn == null) {
                throw new SQLException("Nao foi possivel abrir conexao com o banco.");
            }

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, projeto.getNome());
                stmt.setString(2, projeto.getDescricao());
                stmt.setString(3, projeto.getDataInicio());
                stmt.setString(4, projeto.getDataTerminoPrevista());
                stmt.setString(5, projeto.getStatus());
                stmt.setString(6, projeto.getGerenteCpf());
                return stmt.executeUpdate() > 0;
            }
        }
    }

    public List<Projeto> listarTodos() throws SQLException {
        String sql = "SELECT p.id, p.nome, p.descricao, p.data_inicio, p.data_termino_prevista, p.status, " +
                "u.nome AS gerente_nome, u.cpf AS gerente_cpf, u.perfil AS gerente_perfil " +
                "FROM projetos p INNER JOIN usuarios u ON u.cpf = p.gerente_cpf ORDER BY p.nome";
        return listarPorSql(sql, 0);
    }

    public List<Projeto> listarPorEquipe(int equipeId) throws SQLException {
        String sql = "SELECT p.id, p.nome, p.descricao, p.data_inicio, p.data_termino_prevista, p.status, " +
                "u.nome AS gerente_nome, u.cpf AS gerente_cpf, u.perfil AS gerente_perfil " +
                "FROM projetos p " +
                "INNER JOIN equipe_projetos ep ON ep.projeto_id = p.id " +
                "INNER JOIN usuarios u ON u.cpf = p.gerente_cpf " +
                "WHERE ep.equipe_id = ? ORDER BY p.nome";
        return listarPorSql(sql, equipeId);
    }

    private List<Projeto> listarPorSql(String sql, int equipeId) throws SQLException {
        List<Projeto> projetos = new ArrayList<>();

        try (Connection conn = ConexaoSQLite.conectar()) {
            if (conn == null) {
                throw new SQLException("Nao foi possivel abrir conexao com o banco.");
            }

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                if (equipeId > 0) {
                    stmt.setInt(1, equipeId);
                }

                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        Usuario gerente = new Usuario(
                                rs.getString("gerente_nome"),
                                rs.getString("gerente_cpf"),
                                rs.getString("gerente_perfil")
                        );
                        projetos.add(new Projeto(
                                rs.getInt("id"),
                                rs.getString("nome"),
                                rs.getString("descricao"),
                                rs.getString("data_inicio"),
                                rs.getString("data_termino_prevista"),
                                rs.getString("status"),
                                gerente
                        ));
                    }
                }
            }
        }

        return projetos;
    }
}
