package br.edu.ifsp.academia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class Database {
    private static final String URL = "jdbc:sqlite:academia.db";

    private Database() { }

    public static Connection conectar() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException exception) {
            throw new SQLException("Driver SQLite não encontrado.", exception);
        }
        return DriverManager.getConnection(URL);
    }

    public static void inicializar() throws SQLException {
        String sql = """
                CREATE TABLE IF NOT EXISTS alunos (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nome TEXT NOT NULL,
                    idade INTEGER NOT NULL,
                    peso REAL NOT NULL,
                    altura REAL NOT NULL,
                    objetivo TEXT NOT NULL
                )
                """;
        try (Connection conexao = conectar(); Statement statement = conexao.createStatement()) {
            statement.execute(sql);
        }
    }
}
