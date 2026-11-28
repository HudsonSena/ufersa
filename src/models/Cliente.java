package models;

import java.sql.ResultSet;
import java.sql.SQLException;

import database.Banco;
import models.Pessoa;

public class Cliente extends Pessoa {
    private String tipoCliente;
    private int servicosConsumidos;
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
        String query = String.format("INSERT INTO clientes (nome, endereco, telefone, email, cpf, tipo_cliente) VALUES ('%s', '%s', '%s', '%s', '%s', '%s')", getNome(), getEndereco(), getTelefone(), getEmail(), getCpf(), tipoCliente);
        return db.queryUpdate(query) > 0;
    }
    
    public boolean atualizarCliente(Banco db) {
        String query = String.format("UPDATE clientes SET nome = '%s', endereco = '%s', telefone = '%s', email = '%s', cpf = '%s', tipo_cliente = '%s' WHERE id = %d", getNome(), getEndereco(), getTelefone(), getEmail(), getCpf(), tipoCliente, id);
        return db.queryUpdate(query) > 0;
    }

    public static Cliente buscarPorId(Banco db, int id) throws SQLException {
        ResultSet rs = db.querySearch(String.format("SELECT * FROM clientes WHERE id = %d", id));
        if (rs != null && rs.next()) {
            return new Cliente(rs.getInt("id"), rs.getString("nome"), rs.getString("endereco"), rs.getString("telefone"), rs.getString("email"), rs.getString("cpf"), rs.getString("tipo_cliente"));
        }
        return null;
    }

    public static boolean removerCliente(Banco db, int id) {
        String query = String.format("DELETE FROM clientes WHERE id = %d", id);
        return db.queryUpdate(query) > 0;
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
            + rs.getDouble("telefone") + " | " 
            + rs.getString("email") + " | " 
            + rs.getString("cpf") + " | " 
            + rs.getString("tipo_cliente"));
        }
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente() {
        this.tipoCliente = tipoCliente;
    }

    @Override
    public void consultarDados() {
        super.consultarDados();
        System.out.println("Tipo Cliente: "+ tipoCliente);
    }

    @Override
    public String getNome() {
        return super.getNome();
    }

    @Override
    public String getTelefone() {
        return super.getTelefone();
    }

    @Override
    public String getEndereco() {
        return super.getEndereco();
    }

    @Override
    public String getTelefone() {
        return super.getTelefone();
    }

    @Override
    public String getEmail() {
        return super.getEmail();
    }

    @Override
    public String getCpf() {
        return super.getCpf();
    }

}
