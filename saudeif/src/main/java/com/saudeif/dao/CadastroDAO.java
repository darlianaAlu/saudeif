package com.saudeif.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.saudeif.modelo.Cadastro;
import com.saudeif.dao.util.Conexao;

public class CadastroDAO {

    private Connection connection;

    private void conectar() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = Conexao.getConexao();
        }
    }

    private void desconectar() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }

    // ======================
    // INSERIR
    // ======================
    public Cadastro inserir(Cadastro cadastro) throws SQLException {

        String sql = "INSERT INTO cadastro (nome, email, whatsapp, mensagem) VALUES (?, ?, ?, ?)";

        conectar();

        PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        statement.setString(1, cadastro.getNome());
        statement.setString(2, cadastro.getEmail());
        statement.setString(3, cadastro.getWhatsapp());
        statement.setString(4, cadastro.getMensagem());

        statement.executeUpdate();

        ResultSet resultSet = statement.getGeneratedKeys();
        long id = 0;

        if (resultSet.next()) {
            id = resultSet.getLong(1); // correto
        }

        statement.close();
        desconectar();

        cadastro.setId(id);
        return cadastro;
    }

    // ======================
    // LISTAR TODOS
    // ======================
    public List<Cadastro> listarTodos() throws SQLException {

        List<Cadastro> lista = new ArrayList<>();

        String sql = "SELECT * FROM cadastro";

        conectar(); 

        Statement statement = connection.createStatement();
        ResultSet rs = statement.executeQuery(sql);

        while (rs.next()) {
            Cadastro c = new Cadastro(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("email"),
                rs.getString("whatsapp"),
                rs.getString("mensagem")
            );
            lista.add(c);
        }

        rs.close();
        statement.close();
        desconectar();

        return lista;
    }

    // ======================
    // EXCLUIR
    // ======================
    public boolean excluir(Cadastro cadastro) throws SQLException {

        String sql = "DELETE FROM cadastro WHERE id = ?"; // corrigido

        conectar();

        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setLong(1, cadastro.getId());

        boolean apagou = statement.executeUpdate() > 0;

        statement.close();
        desconectar();

        return apagou;
    }
}
