package admin.services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import database.Conexao;

public class estatisticas {
    public static void estatistica() {

    int totalAdmin = 0;
    int totalUsuario = 0;

    try {

        Connection conexao = Conexao.conectar();

        String sql =
                "SELECT * FROM usuarios";

        PreparedStatement stmt =
                conexao.prepareStatement(sql);

        ResultSet rs =
                stmt.executeQuery();

        System.out.println("\n=== ESTATÍSTICAS ===");
        System.out.println("Lista completa de usuários:");

        while (rs.next()) {

            String id = rs.getString("id");
            String nome = rs.getString("nome");
            String tipo = rs.getString("tipo");

            System.out.println(
                    "ID: " + id +
                    " | Nome: " + nome +
                    " | Tipo: " + tipo
            );

            if (tipo.equals("ADMIN")) {
                totalAdmin++;
            } else {
                totalUsuario++;
            }
        }

        System.out.println("\nQuantidade de ADMIN: "
                + totalAdmin);

        System.out.println("Quantidade de USER: "
                + totalUsuario);

        System.out.println("Total geral de usuários: "
                + (totalAdmin + totalUsuario));

        rs.close();
        stmt.close();
        conexao.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
}