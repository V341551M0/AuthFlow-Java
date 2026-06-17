package admin.services;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import database.Conexao;

public class atualizarUser {
    private static Scanner scanner = new Scanner(System.in);

    public static void atUser() {

    System.out.print("Digite o nome do usuário a atualizar: ");
    String nomeBusca = scanner.nextLine();

    try {

        Connection conexao = Conexao.conectar();

        String sqlBusca =
                "SELECT * FROM usuarios WHERE nome = ?";

        PreparedStatement stmtBusca =
                conexao.prepareStatement(sqlBusca);

        stmtBusca.setString(1, nomeBusca);

        ResultSet rs = stmtBusca.executeQuery();

        if (!rs.next()) {
            System.out.println("Usuário não encontrado.");

            rs.close();
            stmtBusca.close();
            conexao.close();

            return;
        }

        String nomeAtual = rs.getString("nome");
        String senhaAtual = rs.getString("senha");
        String tipoAtual = rs.getString("tipo");
        String id = rs.getString("id");

        System.out.println("Deixe em branco para manter o valor atual.");

        System.out.print("Novo nome (" + nomeAtual + "): ");
        String novoNome = scanner.nextLine();

        if (novoNome.isBlank()) {
            novoNome = nomeAtual;
        }

        System.out.print("Nova senha: ");
        String novaSenha = scanner.nextLine();

        if (novaSenha.isBlank()) {
            novaSenha = senhaAtual;
        }

        System.out.print("Novo tipo (ADMIN/USER) atual: "
                + tipoAtual + ": ");

        String novoTipo = scanner.nextLine().toUpperCase();

        if (novoTipo.isBlank()) {
            novoTipo = tipoAtual;
        }

        String sqlUpdate =
                "UPDATE usuarios SET nome = ?, senha = ?, tipo = ? WHERE id = ?";

        PreparedStatement stmtUpdate =
                conexao.prepareStatement(sqlUpdate);

        stmtUpdate.setString(1, novoNome);
        stmtUpdate.setString(2, novaSenha);
        stmtUpdate.setString(3, novoTipo);
        stmtUpdate.setString(4, id);

        int linhas = stmtUpdate.executeUpdate();

        if (linhas > 0) {
            System.out.println("Usuário atualizado com sucesso!");
        }

        rs.close();
        stmtBusca.close();
        stmtUpdate.close();
        conexao.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
    }
}