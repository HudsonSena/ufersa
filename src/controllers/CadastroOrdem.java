package controllers;

import database.Banco;
import models.Cliente;
import models.OrdemServico;

public class CadastroOrdem {

    public static String executar(Banco db) {
        String titulo = Validacoes.lerTitulo();
        Double valor = Validacoes.lerValor();

        String cpf = "00000000000";
        String nomecliente = "Consumidor";
        String placa = "000000";

        if (Validacoes.lerSimNao("CPF na nota?")) {
            cpf = Validacoes.lerCpf();
            Cliente cliente = db.buscarClientePorCpf(cpf);

            if (cliente == null) {
                System.out.println("Cliente não encontrado no sistema.");
                if (Validacoes.lerSimNao("Deseja cadastrar um novo cliente?")) {
                    CadastroCliente.executar(db);
                    cliente = db.buscarClientePorCpf(cpf);
                }
            }

            if (cliente != null) {
                System.out.println("\n--- Cliente Encontrado ---");
                System.out.println("Nome: " + cliente.getNome());
                System.out.println("Telefone: " + cliente.getTelefone());
                if (!Validacoes.lerSimNao("Deseja confirmar este cliente?")) {
                    System.out.println("Operação cancelada pelo usuário.");
                    return null;
                }
                nomecliente = cliente.getNome();
            } else {
                System.out.println("Prosseguindo com o CPF na nota sem cadastrar na base.");
                nomecliente = Validacoes.lerNome();
            }

            if (Validacoes.lerSimNao("Cadastrar veículo?")) {
                placa = Validacoes.lerPlaca();

                if (db.verificarPlacaExistente(placa, cpf)) {
                    System.out.println("Este veículo já está cadastrado para este CPF. Ele será usado na ordem.");
                } else {
                    CadastroVeiculo.executar(db, cpf, placa);
                }
            }
        }

        if (new OrdemServico(titulo, valor, nomecliente, cpf, placa).cadastrarOrdem(db)) {
            System.out.println("Ordem cadastrada com sucesso!");
        } else {
            System.err.println("Erro ao cadastrar ordem.");
        }

        return cpf;
    }
}
