package user.services;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
import database.Conexao;
import model.Usuario;



public class excluirConta {
    private static Scanner scanner = new Scanner(System.in);

    public static boolean excluir(Usuario usuario) {
        System.out.print(
            "Tem certeza que deseja excluir sua conta? (s/n): ");

    String resp = scanner.nextLine();

    if (!resp.equalsIgnoreCase("s")) {
        System.out.println("Exclusão cancelada.");
        return false;
    }

    try {

        Connection conexao = Conexao.conectar();

        String sql =
                "DELETE FROM usuarios WHERE id = ?";

        PreparedStatement stmt =
                conexao.prepareStatement(sql);

        stmt.setString(1, usuario.getId());

        int linhas = stmt.executeUpdate();

        stmt.close();
        conexao.close();

        if (linhas > 0) {

            System.out.println(
                    "Conta excluída. Você será redirecionado ao menu inicial.");

            return true;
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
    }
}