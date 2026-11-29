package models;

import database.Banco;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Veiculo {
    private String modelo;
    private String marca;
    private String placa;
    private String ano;
    private String cpfCliente;

    public Veiculo(String modelo, String marca, String placa, String ano, String cpfCliente) {
        this.modelo = modelo;
        this.marca = marca;
        this.placa = placa;
        this.ano = ano;
        this.cpfCliente = cpfCliente;
    }

    public boolean cadastrarVeiculo(Banco db) {
        String sql = "INSERT INTO veiculos (modelo, marca, placa, ano, cpf_cliente) VALUES (?, ?, ?, ?, ?)";
        return db.executarUpdate(sql, modelo, marca, placa, ano, cpfCliente) > 0;
    }

    public static void listarVeiculos(Banco db) throws SQLException {
        ResultSet rs = db.querySearch("SELECT * FROM veiculos");
        if (rs == null) {
            return;
        }
        while (rs.next()) {
            System.out.println(rs.getInt("id") + " | " + rs.getString("modelo") + " | " + rs.getString("marca") + " | " + rs.getString("placa") + " | " + rs.getString("ano") + " | " + rs.getString("cpf_cliente"));
        }
    }

    public void consultarVeiculo() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Marca: " + marca);
        System.out.println("Placa: " + placa);
        System.out.println("Ano: " + ano);
        System.out.println("CPF cliente: " + cpfCliente);
    }

    public void consultarOrdens() {
    }
}
