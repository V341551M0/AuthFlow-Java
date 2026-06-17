package admin.services;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
import database.Conexao;



public class buscarUsuario {
    public static void buscaUsuario() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome do Usuario: ");
        String nomeDigitado = scanner.nextLine();

        boolean usuarioEncontrado = false;

        try {
    Connection conexao = Conexao.conectar();

    String sql =
            "SELECT * FROM usuarios WHERE nome = ?";

    PreparedStatement stmt =
            conexao.prepareStatement(sql);

    stmt.setString(1, nomeDigitado);

    ResultSet rs = stmt.executeQuery();

    if (rs.next()) {

        System.out.println("ID: " +
                rs.getString("id"));

        System.out.println("Nome: " +
                rs.getString("nome"));

        System.out.println("Tipo: " +
                rs.getString("tipo"));

    } else {
        System.out.println("Usuário não encontrado.");
    }

    rs.close();
    stmt.close();
    conexao.close();

} catch (SQLException e) {
    e.printStackTrace();
}
    }
}
