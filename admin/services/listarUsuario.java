package admin.services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import database.Conexao;
import sistema.Sistema;

public class listarUsuario {
    public static void ListaUsario() {
        System.out.println("========================");
        System.out.println("LISTA DE USUÁRIOS");
        System.out.println("========================");

    try {
    Connection conexao = Conexao.conectar();

    String sql = "SELECT * FROM usuarios";

    PreparedStatement stmt =
            conexao.prepareStatement(sql);

    ResultSet rs = stmt.executeQuery();

boolean encontrou = false;

while (rs.next()) {

    encontrou = true;

    System.out.println("------------------");
    System.out.println("ID: " + rs.getString("id"));
    System.out.println("Nome: " + rs.getString("nome"));
    System.out.println("Tipo: " + rs.getString("tipo"));
}

if (!encontrou) {
    System.out.println("Nenhum usuário cadastrado.");
}

    rs.close();
    stmt.close();
    conexao.close();

} catch (SQLException e) {
    e.printStackTrace();
}
    }
}
