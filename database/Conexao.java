package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL =
        "jdbc:mysql://localhost:3306/authflow";

    private static final String USUARIO = "root";

    private static final String SENHA = "12345";

    public static Connection conectar() {
        try {
            Connection conn =
                    DriverManager.getConnection(
                            URL,
                            USUARIO,
                            SENHA);

            System.out.println("Conectado ao MySQL!");
            return conn;

        } catch (SQLException e) {
            System.out.println("Erro na conexão!");
            e.printStackTrace();
            return null;
        }
    }
}