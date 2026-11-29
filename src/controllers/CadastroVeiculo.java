package controllers;

import database.Banco;
import models.Veiculo;

public class CadastroVeiculo {

    public static void executar(Banco db, String cpf, String placa) {
        String modelo = Validacoes.lerTexto("Modelo");
        String marca = Validacoes.lerTexto("Marca");
        String ano = Validacoes.lerAno();

        if (new Veiculo(modelo, marca, placa, ano, cpf).cadastrarVeiculo(db)) {
            System.out.println("Veículo cadastrado com sucesso!");
        } else {
            System.err.println("Erro ao cadastrar veículo.");
        }
    }
}
