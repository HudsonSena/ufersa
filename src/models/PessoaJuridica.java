package models;

import database.Banco;

public class PessoaJuridica extends Cliente {
    private String cnpj;
    private String tipoOrgao;

    public PessoaJuridica(String nome, String endereco, String telefone, String email, String cpf, String tipoCliente, String cnpj, String tipoOrgao) {
        super(nome, endereco, telefone, email, cpf, tipoCliente);
        this.cnpj = cnpj;
        this.tipoOrgao = tipoOrgao;
    }

    public boolean cadastrarClienteJu(Banco db) {
        String sql = "INSERT INTO clientes (nome, endereco, telefone, email, cpf, tipo_cliente, cnpj, tipo_orgao) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        return db.executarUpdate(sql, getNome(), getEndereco(), getTelefone(), getEmail(), getCpf(), getTipoCliente(), cnpj, tipoOrgao) > 0;
    }

    public boolean validarCNPJ() {
        return cnpjValido(cnpj);
    }

    public static boolean cnpjValido(String cnpj) {
        if (cnpj == null || !cnpj.matches("\\d{14}") || cnpj.chars().distinct().count() == 1) {
            return false;
        }
        return calcularDigito(cnpj, 12) == cnpj.charAt(12) - '0'
                && calcularDigito(cnpj, 13) == cnpj.charAt(13) - '0';
    }

    private static int calcularDigito(String cnpj, int quantidade) {
        int soma = 0;
        int peso = quantidade - 7;
        for (int i = 0; i < quantidade; i++) {
            soma += (cnpj.charAt(i) - '0') * peso;
            peso--;
            if (peso < 2) {
                peso = 9;
            }
        }
        int resto = soma % 11;
        return resto < 2 ? 0 : 11 - resto;
    }
    
    public void consultarDadosEmpresa() {
        System.out.println("CNPJ: " + cnpj);
        System.out.println("Tipo de Órgão: " + tipoOrgao);
    }
}
