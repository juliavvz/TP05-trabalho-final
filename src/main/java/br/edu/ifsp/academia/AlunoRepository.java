package br.edu.ifsp.academia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AlunoRepository {
    public void inserir(Aluno aluno) throws SQLException {
        String sql = "INSERT INTO alunos (nome, idade, peso, altura, objetivo) VALUES (?, ?, ?, ?, ?)";
        try (Connection conexao = Database.conectar(); PreparedStatement statement = conexao.prepareStatement(sql)) {
            statement.setString(1, aluno.getNome());
            statement.setInt(2, aluno.getIdade());
            statement.setFloat(3, aluno.getPeso());
            statement.setFloat(4, aluno.getAltura());
            statement.setString(5, aluno.getObjetivo());
            statement.executeUpdate();
        }
    }
}
