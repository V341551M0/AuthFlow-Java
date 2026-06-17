package admin.services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
import java.util.UUID;

import database.Conexao;

public class cadastrarAdmin {
    

    public static void cdAdmin() {
        Scanner scanner = new Scanner(System.in);
        

        System.out.print("Nome do administrador: ");
        String nome = scanner.nextLine();

        System.out.print("Senha do administrador: ");
        String senha = scanner.nextLine();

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
            stmt.setString(4, "ADMIN");

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Administrador cadastrado com sucesso!");
                System.out.println("ID: " + id);
            }

            stmt.close();
            conexao.close();

        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar administrador.");
            e.printStackTrace();
        }
    }
}