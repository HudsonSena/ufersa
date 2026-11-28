package controllers;
import database.Banco;
import java.sql.SQLException;
import java.util.Scanner;
import models.Cliente;

public class ClienteMenu {
    static Scanner entrada = new Scanner(System.in);
    public static void main(String[] args) {
        Banco db = new Banco();        
        System.out.println("=== Clientes ===");
        int op = -1;
        
        while (op != 0) {
            System.out.println("1 - Listar clientes");
            System.out.println("2 - Cadastrar clientes");
            System.out.println("3 - Atualizar clientes");
            System.out.println("4 - Excluir clientes");
            System.out.println("0 - Sair");
            System.out.print("Digite a opção desejada: ");     
            try {
                op = Validacoes.lerNumero();
                if(op == 1) {
                    System.out.println("=== Lista de clientes ===");
                    Cliente.listarClientes(db);
                    System.out.println("=========================");
                } else if (op == 2) {
                    System.out.println("=== Cadastrar cliente ===");
                    CadastroCliente.main(null);
                    System.out.println("=========================");
                } else if (op == 3) {
                    System.out.println("=== Atualizar cliente ===");
                    System.out.print("ID do cliente: ");
                    int id = Integer.parseInt(entrada.nextLine());
                    Cliente cliente = Cliente.buscarPorId(db, id);
                    if (cliente == null) {
                        System.out.println("Cliente nao encontrado.");
                    } else {
                        System.out.println("Editando: " + cliente.getNome() + " | " + cliente.getCpf());
                        String nome = Validacoes.lerNome();
                        String endereco = Validacoes.lerEndereco();
                        String telefone = Validacoes.lerTelefone();
                        String email = Validacoes.lerEmail();
                        String cpf = Validacoes.lerCpf();
                        String tipoCliente = Validacoes.lerTipoCliente();
                        if (new Cliente(id,nome, endereco, telefone, email, cpf, tipoCliente).atualizarCliente(db)) {
                            System.out.println("Cliente atualizado.");
                        }
                    }
                    System.out.println("=========================");            
                } else if (op == 4) {
                    System.out.println("=== Excluir cliente ===");
                    System.out.print("ID do cliente: ");
                    int id = Integer.parseInt(entrada.nextLine());
                    if (Cliente.removerCliente(db, id)) {
                        System.out.println("Cliente removido.");
                    } else {
                        System.out.println("Cliente nao encontrado.");
                    }
                    System.out.println("=========================");                    
                } else if (op == 0) {
                    System.out.println("Voltando para o login.");
                    break;
                } else {
                    System.out.println("Opcao invalida.");
                }
            } catch (NumberFormatException e) {
                System.err.println("Digite um número válido");
            } catch (SQLException e) {
                System.out.println("Erro no banco: " + e.getMessage());
            }
        }
    }    
}