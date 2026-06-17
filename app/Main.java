package app;
import java.util.Scanner;
import java.util.UUID;
import model.Usuario;
import database.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import sistema.Sistema;


public class Main {
    

    public static void main (String[] args) {
        Conexao.conectar();
        Scanner scanner = new Scanner(System.in);
        int opcaoEscolha = -1;
        
        while (opcaoEscolha != 0) {
            System.out.println("==========");
            System.out.println(" AuthFlow");
            System.out.println("==========");

            System.out.println("[1]. Login");
            System.out.println("[2]. Cadastrar-se");
            System.out.println("[0]. Sair");
            System.out.print("\nEscolha uma das opções acima: ");
            
            opcaoEscolha = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcaoEscolha) {
                case 1:
                    loginUsuario();
                    break;
                case 2:
                    cadastrarUsuario();
                    break;
                case 0:
                    System.out.println("Encerrando sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }
        
        scanner.close();
    }

    public static void loginUsuario() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("================");
        System.out.println("Login do Usuario");
        System.out.println("================");

        System.out.print("Digite seu Usuario: ");
        String usuarioDigitado = scanner.nextLine();

        System.out.print("Digite a sua Senha: ");
        String senhaDigitada = scanner.nextLine();

        
        try {

    Connection conexao = Conexao.conectar();

    String sql =
            "SELECT * FROM usuarios WHERE nome = ? AND senha = ?";

    PreparedStatement stmt =
            conexao.prepareStatement(sql);

    stmt.setString(1, usuarioDigitado);
    stmt.setString(2, senhaDigitada);

    ResultSet rs = stmt.executeQuery();


    if (rs.next()) {

        Sistema.usuarioLogado = new Usuario(
        rs.getString("id"),
        rs.getString("nome"),
        rs.getString("senha"),
        rs.getString("tipo")
        );

        String tipo = rs.getString("tipo");

        System.out.println("Login realizado com sucesso!");

        if (tipo.equals("ADMIN")) {
            admin.AreaAdministrador.menuAdmin();
        } else {
            user.AreaUsuario.menuUsuario();
        }

    } else {
        System.err.println("Usuário ou senha incorretos.");
    }

    rs.close();
    stmt.close();
    conexao.close();

} catch (SQLException e) {
    e.printStackTrace();
}
    }

    public static void cadastrarUsuario() {
        Scanner scanner = new Scanner(System.in); 

        System.out.println("===================");
        System.out.println("Cadastro de Usuario");
        System.out.println("===================");

        System.out.print("Usuario: ");
        String usuarioDigitado = scanner.nextLine();

        System.out.print("Senha: ");
        String senhaDigitada = scanner.nextLine();

        String id = UUID.randomUUID().toString();


        Usuario novoUsuario = new Usuario(
            id, 
            usuarioDigitado, 
            senhaDigitada, 
            "USER");
    try {

    Connection conn = Conexao.conectar();

    String sql =
        "INSERT INTO usuarios (id, nome, senha, tipo) VALUES (?, ?, ?, ?)";

    PreparedStatement stmt =
        conn.prepareStatement(sql);

    stmt.setString(1, id);
    stmt.setString(2, usuarioDigitado);
    stmt.setString(3, senhaDigitada);
    stmt.setString(4, "USER");

    stmt.executeUpdate();

    stmt.close();
    conn.close();

    System.out.println("Usuário cadastrado com sucesso!");
    System.out.println("ID: " + id);

} catch (Exception e) {
    e.printStackTrace();
}

        System.out.println("Usuário cadastrado com sucesso!");
        System.out.println("ID: " + id.substring(0, 8));
    }
}
