package models;

import database.Banco;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Usuario {
    private int id;
    private String nome;
    private String username;
    private String email;
    private String password;

    public Usuario(String nome, String username, String email, String password) {
        this.nome = nome;
        this.username = username;
        this.email = email;
        this.password = password;
    }

    public Usuario(int id, String nome, String username, String email, String password) {
        this(nome, username, email, password);
        this.id = id;
    }

    public boolean cadastrarUsuario(Banco db) {
        String query = String.format("INSERT INTO usuarios (nome, username, email, password) VALUES ('%s', '%s', '%s', '%s')", nome, username, email, password);
        return db.queryUpdate(query) > 0;
    }

    public boolean atualizarUsuario(Banco db) {
        String query = String.format("UPDATE usuarios SET nome = '%s', username = '%s', email = '%s', password = '%s' WHERE id = %d", nome, username, email, password, id);
        return db.queryUpdate(query) > 0;
    }

    public static void listarUsuarios(Banco db) throws SQLException {
        ResultSet rs = db.querySearch("SELECT * FROM usuarios");
        if (rs == null) {
            return;
        }
        while (rs.next()) {
            System.out.println(rs.getInt("id") + " | " + rs.getString("nome") + " | " + rs.getString("email"));
        }
    }

    public static Usuario buscarPorId(Banco db, int id) throws SQLException {
        ResultSet rs = db.querySearch(String.format("SELECT * FROM usuarios WHERE id = %d", id));
        if (rs != null && rs.next()) {
            return new Usuario(rs.getInt("id"), rs.getString("nome"), rs.getString("username"), rs.getString("email"), rs.getString("password"));
        }
        return null;
    }

    public static boolean removerUsuario(Banco db, int id) {
        String query = String.format("DELETE FROM usuarios WHERE id = %d", id);
        return db.queryUpdate(query) > 0;
    }

    public void consultarDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Email: " + email);
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }
    
}
