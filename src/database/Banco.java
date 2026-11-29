package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import models.Cliente;

public class Banco {

    private Connection db = null;

    public Banco() {
        try {
            this.db = DriverManager.getConnection("jdbc:sqlite:sistema.db");
        } catch (SQLException e) {
            System.out.println("Erro ao conectar ao banco: " + e.getMessage());
        }
    }

    public boolean conectado() {
        return db != null;
    }

    public void desconectar() {
        try {
            if (db != null) {
                db.close();
            }
        } catch (SQLException e) {
            System.out.println("Erro ao desconectar: " + e.getMessage());
        }
    }

    public ResultSet querySearch(String sql, Object... parametros) {
        try {
            PreparedStatement stmt = db.prepareStatement(sql);
            preencher(stmt, parametros);
            stmt.closeOnCompletion();
            return stmt.executeQuery();
        } catch (SQLException e) {
            System.out.println("Erro no banco: " + e.getMessage());
            return null;
        }
    }

    public int executarUpdate(String sql, Object... parametros) {
        try (PreparedStatement stmt = db.prepareStatement(sql)) {
            preencher(stmt, parametros);
            return stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro no banco (Update): " + e.getMessage());
            return 0;
        }
    }

    private boolean existe(String sql, Object... parametros) {
        try (PreparedStatement stmt = db.prepareStatement(sql)) {
            preencher(stmt, parametros);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("Erro ao consultar o banco: " + e.getMessage());
            return false;
        }
    }

    private void preencher(PreparedStatement stmt, Object[] parametros) throws SQLException {
        for (int i = 0; i < parametros.length; i++) {
            stmt.setObject(i + 1, parametros[i]);
        }
    }

    public boolean validarLogin(String username, String senha) {
        return existe("SELECT 1 FROM usuarios WHERE username = ? AND password = ?", username, senha);
    }

    public boolean verificarCPFExistente(String cpf) {
        return existe("SELECT 1 FROM clientes WHERE cpf = ?", cpf);
    }

    public boolean verificarEmailExistente(String email) {
        return existe("SELECT 1 FROM usuarios WHERE email = ?", email);
    }

    public boolean verificarPlacaExistente(String placa, String cpf) {
        return existe("SELECT 1 FROM veiculos WHERE placa = ? AND cpf_cliente = ?", placa, cpf);
    }

    public Cliente buscarClientePorCpf(String cpf) {
        try (PreparedStatement stmt = db.prepareStatement("SELECT * FROM clientes WHERE cpf = ?")) {
            stmt.setString(1, cpf);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Cliente(rs.getString("nome"), rs.getString("endereco"), rs.getString("telefone"),
                            rs.getString("email"), cpf, rs.getString("tipo_cliente"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar cliente por CPF: " + e.getMessage());
        }
        return null;
    }
}
