package controllers;
import database.Banco;

public class Login {

    public static void executar(Banco db) {
        boolean loginValido = false;
        String op = "1";

        while (!loginValido && !op.equals("0")) {

            String username = Validacoes.lerUsername();
            String password = Validacoes.lerPassword();

                loginValido = db.validarLogin(username, password);

                if (loginValido) {
                    System.out.println("Login realizado com sucesso!");
                    MenuOpcoes.executar(db);
                } else {
                    System.err.println("Username ou senha incorretos!");
                
                    System.out.println("Digite 0 para sair ou qualquer outra tecla para tentar novamente.");
                    op = Validacoes.lerOpcaoTexto();
                }
        }
    }
}