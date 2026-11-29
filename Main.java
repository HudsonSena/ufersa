import controllers.CadastroUsuario;
import controllers.Login;
import controllers.Validacoes;
import database.Banco;
import database.CriarBanco;
import java.sql.SQLException;
import java.util.NoSuchElementException;
import models.Usuario;

public class Main {
    public static void main(String[] args) {
        Banco db = new Banco();
        if (!db.conectado()) {
            return;
        }

        CriarBanco.criar(db);
        System.out.println("Bem-vindo ao sistema de estética automotiva!");

        try {
            menu(db);
        } catch (NoSuchElementException e) {
            System.err.println("\nEntrada encerrada. Saindo do sistema.");
        } finally {
            db.desconectar();
        }
    }

    private static void menu(Banco db) {
        int op = -1;

        while (op != 0) {
            System.out.println("1 - Fazer login");
            System.out.println("2 - Listar usuários");
            System.out.println("3 - Cadastrar usuário");
            System.out.println("4 - Atualizar usuário");
            System.out.println("5 - Excluir usuário");
            System.out.println("0 - Sair");
            System.out.print("Digite a opção desejada: ");
            try {
                op = Validacoes.lerNumero();
                if(op == 1) {
                    System.out.println("=== Login ===");
                    Login.executar(db);
                    System.out.println("=============");
                } else if (op == 2) {
                    System.out.println("=== Lista de usuários ===");
                    Usuario.listarUsuarios(db);
                    System.out.println("=========================");
                } else if (op == 3) {
                    System.out.println("=== Cadastrar usuário ===");
                    CadastroUsuario.executar(db);
                } else if (op == 4) {
                    System.out.println("=== Atualizar usuário ===");
                    System.out.print("ID do usuario: ");
                    int id = Validacoes.lerNumero();
                    Usuario usuario = Usuario.buscarPorId(db, id);
                    if (usuario == null) {
                        System.out.println("Usuario nao encontrado.");
                    } else {
                        System.out.println("Editando: " + usuario.getNome() + " | " + usuario.getEmail());
                        String nome = Validacoes.lerNome();
                        String username = Validacoes.lerUsername();
                        String email = Validacoes.lerEmail();
                        String password = Validacoes.lerPassword();
                        if (new Usuario(id, nome, username, email, password).atualizarUsuario(db)) {
                            System.out.println("Usuario atualizado.");
                        }
                    }
                } else if (op == 5) {
                    System.out.println("=== Excluir usuário ===");
                    System.out.print("ID do usuario: ");
                    int id = Validacoes.lerNumero();
                    if (Usuario.removerUsuario(db, id)) {
                        System.out.println("Usuario removido.");
                    } else {
                        System.out.println("Usuario nao encontrado.");
                    }
                } else if (op == 0){
                    System.out.println("Encerrando aplicação.");
                    break;
                }
            } catch (SQLException e) {
                System.out.println("Erro no banco: " + e.getMessage());
            }
        }
    }
}
