package models;

import database.Banco;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrdemServico {
    private String titulo;
    private StatusOs status;
    private Double valor;
    private String nomecliente;
    private String cpf;
    private String placa;

    public OrdemServico(String titulo, Double valor, String nomecliente, String cpf, String placa) {
        this.titulo = titulo;
        this.status = StatusOs.ABERTA;
        this.valor = valor;
        this.cpf = cpf;
        this.placa = placa;
        this.nomecliente = nomecliente;
    }

    public boolean cadastrarOrdem(Banco db) {
        String sql = "INSERT INTO servicos (titulo, status, valor, nome_cliente, cpf, placa, data) VALUES (?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP)";
        return db.executarUpdate(sql, titulo, status.name(), valor, nomecliente, cpf, placa) > 0;
    }

    public static void listarOrdens(Banco db) throws SQLException {
        ResultSet rs = db.querySearch("SELECT * FROM servicos");
        if (rs == null) {
            return;
        }
        while (rs.next()) {
            System.out.println(rs.getInt("id") + " | " 
            + rs.getString("titulo") + " | " 
            + rs.getString("status") + " | " 
            + rs.getDouble("valor") + " | " 
            + rs.getString("nome_cliente") + " | " 
            + rs.getString("cpf") + " | " 
            + rs.getString("placa"));
        }
    }

    public void abrirOrdem() {
        this.status = StatusOs.ABERTA;
    }

    public void atualizarStatus() {
        this.status = StatusOs.EM_ANDAMENTO;
    }

    public void consultarOrdem() {
        System.out.println("Nome: " + titulo);
        System.out.println("Status: " + status);
        System.out.println("Valor: " + valor);
        System.out.println("CPF: " + cpf);
        System.out.println("Cliente: " + nomecliente);
    }

    public void finalizarOrdem() {
        this.status = StatusOs.CONCLUIDA;
    }

    public void cancelarOrdem() {
        this.status = StatusOs.CANCELADA;
    }
}
