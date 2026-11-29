# Sistema de Gerenciamento de Estética Automotiva

Projeto Final de Programação Orientada a Objetos (PEX0130) - UFERSA.

Sistema em Java, em modo console, com persistência em SQLite.

## Funcionalidades

- Login e gerenciamento de usuários (listar, cadastrar, atualizar e excluir)
- Gerenciamento de clientes pessoa física e jurídica (listar, cadastrar, atualizar e excluir)
- Cadastro de veículos e listagem de veículos
- Cadastro e listagem de ordens de serviço

## Como executar

Requisito: JDK 17 ou superior.

Linux / macOS:

    javac -cp "lib/*" -d out Main.java $(find src -name "*.java")
    java -cp "out:lib/*" Main

Windows (PowerShell):

    javac -cp "lib/*" -d out Main.java (Get-ChildItem -Recurse src -Filter *.java).FullName
    java -cp "out;lib/*" Main

O arquivo `sistema.db` é criado automaticamente na primeira execução.
