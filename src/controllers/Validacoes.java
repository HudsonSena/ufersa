package controllers;

import java.time.Year;
import java.util.Scanner;
import models.Pessoa;
import models.PessoaJuridica;

public class Validacoes {
    static Scanner entrada = new Scanner(System.in);

    public static boolean nomeValido(String nome) {
        return nome.matches("[\\p{L} ]{3,}");
    }

    public static boolean tituloValido(String titulo) {
        return titulo.matches("[\\p{L}\\d .,/-]{3,}");
    }

    public static boolean enderecoValido(String endereco) {
        return endereco.matches("[\\p{L}\\d .,/º°ª-]{5,}");
    }

    public static boolean usernameValido(String username) {
        return username.matches("[A-Za-z0-9_.]{3,20}");
    }

    public static boolean placaValida(String placa) {
        return placa.matches("[A-Za-z]{3}-?\\d[A-Za-z0-9]\\d{2}");
    }

    public static boolean textoValido(String texto) {
        return texto.matches("[\\p{L}\\d .-]{2,}");
    }

    public static boolean emailValido(String email) {
        return email.matches("[\\w.-]+@[\\w-]+(\\.[\\w-]+)+");
    }

    public static boolean telefoneValido(String telefone) {
        return telefone.matches("^\\(?\\d{2}\\)?\\s?9?\\d{4}-?\\d{4}$");
    }

    public static boolean cpfValido(String cpf) {
        return cpf.matches("[\\d.-]+") && Pessoa.cpfValido(cpf.replaceAll("\\D", ""));
    }

    public static boolean cnpjValido(String cnpj) {
        return cnpj.matches("[\\d./-]+") && PessoaJuridica.cnpjValido(cnpj.replaceAll("\\D", ""));
    }

    public static boolean numeroValido(String numero) {
        return numero.matches("\\d+");
    }

    public static boolean valorValido(String valor) {
        return valor.matches("^(?:R\\$\\s?)?(\\d{1,3}(?:\\.\\d{3})*|\\d+)(?:,\\d{2})?$");  
    }

    public static boolean senhaValida(String senha) {
        return senha.matches("[a-zA-Z0-9]{5,}");
    }

    public static String lerOpcaoTexto() {
        return entrada.nextLine().trim();
    }

    public static int lerNumero() {
        String numero = entrada.nextLine().trim();

        while (!numero.matches("\\d{1,9}")) {
            System.err.println("Número inválido! Digite apenas números inteiros.");
            System.out.print("Digite novamente: ");
            numero = entrada.nextLine().trim();
        }

        return Integer.parseInt(numero);
    }

    public static Double lerValor() {
        System.out.print("Valor(Ex: 1500,00): ");
        String valorEntrada = entrada.nextLine().trim();

        while (!valorValido(valorEntrada)) {
            System.err.println("Valor inválido!");
            System.out.print("Valor: ");
            valorEntrada = entrada.nextLine().trim();
        }

        String valorLimpo = valorEntrada.replace("R$", "").replace(" ", "").replace(".", "").replace(",", ".");
        return Double.parseDouble(valorLimpo);
    }

    public static boolean lerSimNao(String pergunta) {
        System.out.print(pergunta + " (1 - Sim | 2 - Não): ");
        int opcao = lerNumero();
        while (opcao != 1 && opcao != 2) {
            System.err.println("Opção inválida. Digite 1 ou 2.");
            System.out.print(pergunta + " (1 - Sim | 2 - Não): ");
            opcao = lerNumero();
        }
        return opcao == 1;
    }

    public static String lerNome() {
        System.out.print("Nome: ");
        String nome = entrada.nextLine().trim();
        while (!nomeValido(nome)) {
            System.err.println("Nome invalido. Use apenas letras (minimo 3).");
            System.out.print("Nome: ");
            nome = entrada.nextLine().trim();
        }
        return nome;
    }

    public static String lerTitulo() {
        System.out.print("Título: ");
        String titulo = entrada.nextLine().trim();
        while (!tituloValido(titulo)) {
            System.err.println("Título invalido. Use letras ou números (minimo 3 caracteres).");
            System.out.print("Título: ");
            titulo = entrada.nextLine().trim();
        }
        return titulo;
    }

    public static String lerUsername() {
        System.out.print("Username: ");
        String username = entrada.nextLine().trim();
        while (!usernameValido(username)) {
            System.err.println("Username invalido. Use de 3 a 20 letras, números, ponto ou sublinhado.");
            System.out.print("Username: ");
            username = entrada.nextLine().trim();
        }
        return username;
    }

    public static String lerPassword() {
        System.out.print("Senha: ");
        String senha = entrada.nextLine().trim();
        while (!senhaValida(senha)) {
            System.err.println("Senha invalida. Mínino de 5 caracteres. Letras ou números");
            System.out.print("Senha: ");
            senha = entrada.nextLine().trim();
        }
        return senha;
    }

    public static String lerEndereco() {
        System.out.print("Endereco: ");
        String endereco = entrada.nextLine().trim();
        while (!enderecoValido(endereco)) {
            System.err.println("Endereco invalido. Informe rua, número e bairro (minimo 5 caracteres).");
            System.out.print("Endereco: ");
            endereco = entrada.nextLine().trim();
        }
        return endereco;
    }

    public static String lerEmail() {
        System.out.print("Email: ");
        String email = entrada.nextLine().trim();
        while (!emailValido(email)) {
            System.err.println("Email invalido. Exemplo: nome@email.com");
            System.out.print("Email: ");
            email = entrada.nextLine().trim();
        }
        return email;
    }

    public static String lerTelefone() {
        System.out.print("Telefone: ");
        String telefone = entrada.nextLine().trim();
        while (!telefoneValido(telefone)) {
            System.err.println("Telefone invalido. Exemplo: 999999999");
            System.out.print("Telefone: ");
            telefone = entrada.nextLine().trim();
        }
        return telefone;
    }

    public static String lerCpf() {
        System.out.print("CPF (Digite apenas números): ");
        String cpf = entrada.nextLine().trim();
        while (!cpfValido(cpf)) {
            System.err.println("CPF invalido. Confira os números digitados.");
            System.out.print("CPF (Digite apenas números): ");
            cpf = entrada.nextLine().trim();
        }
        return cpf.replaceAll("\\D", "");
    }

    public static String lerCnpj() {
        System.out.print("CNPJ (Digite apenas números): ");
        String cnpj = entrada.nextLine().trim();
        while (!cnpjValido(cnpj)) {
            System.err.println("CNPJ invalido. Confira os números digitados.");
            System.out.print("CNPJ (Digite apenas números): ");
            cnpj = entrada.nextLine().trim();
        }
        return cnpj.replaceAll("\\D", "");
    }

    public static String lerOrgao() {
        System.out.print("Tipo orgão: ");
        String tipoOrgao = entrada.nextLine().trim();
        while (!nomeValido(tipoOrgao)) {
            System.err.println("Tipo orgao invalido. Apenas letras");
            System.out.print("Tipo orgão: ");
            tipoOrgao = entrada.nextLine().trim();
        }
        return tipoOrgao;
    }

    public static String lerTipoCliente() {
        System.out.print("Digite o tipo de cliente, 1 (Pessoa física) ou 2 (Pessoa jurídica): ");
        int tipo = lerNumero();
        while (tipo != 1 && tipo != 2) {
            System.err.println("Tipo de cliente inválido. Digite 1 para Física ou 2 para Jurídica.");
            System.out.print("Digite o tipo de cliente, 1 (Pessoa física) ou 2 (Pessoa jurídica): ");
            tipo = lerNumero();
        }
        return tipo == 1 ? "Pessoa fisica" : "Pessoa juridica";
    }

    public static String lerTexto(String rotulo) {
        System.out.print(rotulo + ": ");
        String texto = entrada.nextLine().trim();
        while (!textoValido(texto)) {
            System.err.println(rotulo + " inválido. Use letras ou números (minimo 2 caracteres).");
            System.out.print(rotulo + ": ");
            texto = entrada.nextLine().trim();
        }
        return texto;
    }

    public static String lerPlaca() {
        System.out.print("Placa (Ex: ABC-1234 ou ABC1D23): ");
        String placa = entrada.nextLine().trim();
        while (!placaValida(placa)) {
            System.err.println("Placa inválida. Exemplos: ABC-1234 ou ABC1D23");
            System.out.print("Placa: ");
            placa = entrada.nextLine().trim();
        }
        return placa.replace("-", "").toUpperCase();
    }

    public static String lerAno() {
        int anoMaximo = Year.now().getValue() + 1;
        System.out.print("Ano: ");
        String ano = entrada.nextLine().trim();
        while (!ano.matches("\\d{4}") || Integer.parseInt(ano) < 1900 || Integer.parseInt(ano) > anoMaximo) {
            System.err.println("Ano inválido. Informe um ano entre 1900 e " + anoMaximo + ".");
            System.out.print("Ano: ");
            ano = entrada.nextLine().trim();
        }
        return ano;
    }
}
