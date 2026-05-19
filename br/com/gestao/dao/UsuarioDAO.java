package br.com.gestao.dao;

import br.com.gestao.database.ConexaoSQLite;
import br.com.gestao.model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    public boolean salvar(Usuario usuario) throws SQLException {
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario nao pode ser nulo.");
        }

        String sql = "INSERT INTO usuarios (cpf, nome, perfil) VALUES (?, ?, ?)";

        try (Connection conn = ConexaoSQLite.conectar()) {
            if (conn == null) {
                throw new SQLException("Nao foi possivel abrir conexao com o banco.");
            }

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, usuario.getCpf());
                stmt.setString(2, usuario.getNome());
                stmt.setString(3, usuario.getPerfil());
                return stmt.executeUpdate() > 0;
            }
        }
    }

    public List<Usuario> listarTodos() throws SQLException {
        String sql = "SELECT nome, cpf, perfil FROM usuarios ORDER BY nome";
        List<Usuario> usuarios = new ArrayList<>();

        try (Connection conn = ConexaoSQLite.conectar()) {
            if (conn == null) {
                throw new SQLException("Nao foi possivel abrir conexao com o banco.");
            }

            try (PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    usuarios.add(new Usuario(
                            rs.getString("nome"),
                            rs.getString("cpf"),
                            rs.getString("perfil")
                    ));
                }
            }
        }

        return usuarios;
    }
}
