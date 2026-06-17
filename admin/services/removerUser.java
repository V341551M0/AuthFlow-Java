package admin.services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import database.Conexao;

public class removerUser {

    private static Scanner scanner = new Scanner(System.in);

    public static void rmUser() {

        System.out.print("Digite o nome do usuário a remover: ");
        String nome = scanner.nextLine();

        try {

            Connection conexao = Conexao.conectar();

            String sqlBusca =
                    "SELECT * FROM usuarios WHERE nome = ?";

            PreparedStatement stmtBusca =
                    conexao.prepareStatement(sqlBusca);

            stmtBusca.setString(1, nome);

            ResultSet rs = stmtBusca.executeQuery();

            if (!rs.next()) {

                System.out.println("Usuário não encontrado.");

                rs.close();
                stmtBusca.close();
                conexao.close();

                return;
            }

            String id = rs.getString("id");
            String tipo = rs.getString("tipo");

            System.out.println("\nUsuário encontrado:");
            System.out.println("ID: " + id);
            System.out.println("Nome: " + nome);
            System.out.println("Tipo: " + tipo);

            System.out.print(
                    "\nDeseja remover este usuário? (s/n): ");

            String resposta =
                    scanner.nextLine();

            if (!resposta.equalsIgnoreCase("s")) {

                System.out.println(
                        "Remoção cancelada.");

                rs.close();
                stmtBusca.close();
                conexao.close();

                return;
            }

            String sqlDelete =
                    "DELETE FROM usuarios WHERE id = ?";

            PreparedStatement stmtDelete =
                    conexao.prepareStatement(sqlDelete);

            stmtDelete.setString(1, id);

            int linhas =
                    stmtDelete.executeUpdate();

            if (linhas > 0) {

                System.out.println(
                        "Usuário removido com sucesso!");

            } else {

                System.out.println(
                        "Erro ao remover usuário.");
            }

            rs.close();
            stmtBusca.close();
            stmtDelete.close();
            conexao.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}