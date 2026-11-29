package models;

import database.Banco;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Cliente extends Pessoa {
    private String tipoCliente;
    private int id;

    public Cliente(String nome, String endereco, String telefone, String email, String cpf, String tipoCliente) {
        super(nome, endereco, telefone, email, cpf);
        this.tipoCliente = tipoCliente;
    }

    public Cliente(int id, String nome, String endereco, String telefone, String email, String cpf, String tipoCliente) {
        this(nome, endereco, telefone, email, cpf, tipoCliente);
        this.id = id;
    }

    public boolean cadastrarCliente(Banco db) {
        String sql = "INSERT INTO clientes (nome, endereco, telefone, email, cpf, tipo_cliente) VALUES (?, ?, ?, ?, ?, ?)";
        return db.executarUpdate(sql, getNome(), getEndereco(), getTelefone(), getEmail(), getCpf(), tipoCliente) > 0;
    }
    
    public boolean atualizarCliente(Banco db) {
        String sql = "UPDATE clientes SET nome = ?, endereco = ?, telefone = ?, email = ?, cpf = ?, tipo_cliente = ? WHERE id = ?";
        return db.executarUpdate(sql, getNome(), getEndereco(), getTelefone(), getEmail(), getCpf(), tipoCliente, id) > 0;
    }

    public static Cliente buscarPorId(Banco db, int id) throws SQLException {
        ResultSet rs = db.querySearch("SELECT * FROM clientes WHERE id = ?", id);
        if (rs != null && rs.next()) {
            return new Cliente(rs.getInt("id"), rs.getString("nome"), rs.getString("endereco"), rs.getString("telefone"), rs.getString("email"), rs.getString("cpf"), rs.getString("tipo_cliente"));
        }
        return null;
    }

    public static boolean removerCliente(Banco db, int id) {
        return db.executarUpdate("DELETE FROM clientes WHERE id = ?", id) > 0;
    }

    public static void listarClientes(Banco db) throws SQLException {
        ResultSet rs = db.querySearch("SELECT * FROM clientes");
        if (rs == null) {
            return;
        }
        while (rs.next()) {
            System.out.println(rs.getInt("id") + " | " 
            + rs.getString("nome") + " | " 
            + rs.getString("endereco") + " | " 
            + rs.getString("telefone") + " | " 
            + rs.getString("email") + " | " 
            + rs.getString("cpf") + " | " 
            + rs.getString("tipo_cliente"));
        }
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    @Override
    public void consultarDados() {
        super.consultarDados();
        System.out.println("Tipo Cliente: "+ tipoCliente);
    }
}
