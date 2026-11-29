package controllers;

import database.Banco;
import java.sql.SQLException;
import models.OrdemServico;
import models.Veiculo;

public class MenuOpcoes {
    public static void executar(Banco db) {
        int op = -1;
        
        while (op != 0) {
            System.out.println("Escolha uma opção:");
            System.out.println("1 - Criar ordem de serviço");
            System.out.println("2 - Listar ordens de serviço");
            System.out.println("3 - Listar veículos");
            System.out.println("4 - Menu Clientes");         
            System.out.println("0 - Voltar");
            System.out.print("Digite a opção desejada: ");     
            try {
                op = Validacoes.lerNumero();
                if (op == 1) {
                    System.out.println("====================");
                        CadastroOrdem.executar(db);
                        System.out.println("====================");                    
                } else if (op == 2) {
                    System.out.println("====================");
                    System.out.println("Ordens de serviço");
                    OrdemServico.listarOrdens(db);
                    System.out.println("====================");
                } else if (op == 3) {
                    System.out.println("=== Veículos ===");
                    Veiculo.listarVeiculos(db);    
                    System.out.println("====================");              
                } else if (op == 4) {
                    ClienteMenu.executar(db);                    
                } else if (op == 0) {
                    System.out.println("Voltando para o login.");
                    break;
                } else if (op != 0) {
                    System.out.println("Opção inválida. Por favor, escolha uma opção válida.");
                }
            } catch (SQLException e) {
                System.err.println("Erro no banco: " + e.getMessage());
            }
        }

    }    
}
