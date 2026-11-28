package controllers;

import database.Banco;
import java.sql.SQLException;
import java.util.Scanner;
import models.OrdemServico;
import models.Veiculo;

public class MenuOpcoes {
    static Scanner entrada = new Scanner(System.in);
    public static void main(String[] args) {
        int op = -1;
        Banco db = new Banco();
        
        while (op != 0) {
            System.out.println("Escolha uma opção:");
            System.out.println("1 - Criar ordem de serviço");
            System.out.println("2 - Listar ordens de serviço");
            System.out.println("3 - Listar veículos");
            System.out.println("4 - Menu Clientes");         
            System.out.println("0 - Votlar");
            System.out.print("Digite a opção desejada: ");     
            try {
                op = Validacoes.lerNumero();
                if (op == 1) {
                    System.out.println("====================");
                        CadastroOrdem.main(null);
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
                    ClienteMenu.main(null);                    
                } else if (op == 0) {
                    System.out.println("Voltando para o login.");
                    break;
                } else if (op != 0) {
                    System.out.println("Opção inválida. Por favor, escolha uma opção válida.");
                }
            } catch (NumberFormatException e) {
                System.err.println("Digite um número válido");
            } catch (SQLException e) {
                System.err.println("Erro no banco: " + e.getMessage());
            }
        }

    }    
}
