package user.services;
import java.util.Scanner;
import model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import database.Conexao;



public class alterarSenha {
    private static Scanner scanner = new Scanner(System.in);

    public static void alterar(Usuario usuario) {
       System.out.print("Nova senha: ");
    String novaSenha = scanner.nextLine();

    try {

        Connection conexao = Conexao.conectar();

        String sql =
                "UPDATE usuarios SET senha = ? WHERE id = ?";

        PreparedStatement stmt =
                conexao.prepareStatement(sql);

        stmt.setString(1,novaSenha);
        stmt.setString(2, usuario.getId());

        int linhas = stmt.executeUpdate();

        if (linhas > 0) {
            System.out.println("Senha alterado com sucesso!");
        } else {
            System.out.println("Erro ao alterar senha.");
        }

        stmt.close();
        conexao.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
    }
}