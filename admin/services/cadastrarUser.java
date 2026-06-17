package admin.services;

import java.util.Scanner;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.UUID;

import database.Conexao;

public class cadastrarUser {
    private static Scanner scanner = new Scanner(System.in);

    public static void cdUser() {
        System.out.println("--- Cadastrar Novo Usuário (Admin) ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Senha: ");
        String senha = scanner.nextLine();
        System.out.print("Tipo (ADMIN ou USUARIO): ");
        String tipo = scanner.nextLine().toUpperCase();

        String id = UUID.randomUUID().toString();

try {

    Connection conexao = Conexao.conectar();

    String sql =
            "INSERT INTO usuarios (id, nome, senha, tipo) VALUES (?, ?, ?, ?)";

    PreparedStatement stmt =
            conexao.prepareStatement(sql);

    stmt.setString(1, id);
    stmt.setString(2, nome);
    stmt.setString(3, senha);
    stmt.setString(4, tipo);

    int linhas = stmt.executeUpdate();

    if (linhas > 0) {
        System.out.println("Usuário cadastrado com sucesso!");
        System.out.println("ID: " + id);
    }

    stmt.close();
    conexao.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
    }
}