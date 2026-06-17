package user.services;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
import database.Conexao;
import model.Usuario;


public class alterarNome {
    private static Scanner scanner = new Scanner(System.in);

    public static void alterar(Usuario usuario) {
        System.out.print("Novo nome: ");
    String novoNome = scanner.nextLine();

    try {

        Connection conexao = Conexao.conectar();

        String sql =
                "UPDATE usuarios SET nome = ? WHERE id = ?";

        PreparedStatement stmt =
                conexao.prepareStatement(sql);

        stmt.setString(1, novoNome);
        stmt.setString(2, usuario.getId());

        int linhas = stmt.executeUpdate();

        if (linhas > 0) {
            System.out.println("Nome alterado com sucesso!");
        } else {
            System.out.println("Erro ao alterar nome.");
        }

        stmt.close();
        conexao.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
    }
}