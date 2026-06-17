package admin;
import java.util.Scanner;
public class AreaAdministrador {
    public static void menuAdmin() {
        Scanner scanner = new Scanner(System.in);
        int opcaoEscolha = -1;

        
        do {
        System.out.println("================");
        System.out.println("Bem-vindo ADMIN!");
        System.out.println("================");
        System.out.println("O que deseja fazer?");

        System.out.println("[1] - Listar Usuarios");
        System.out.println("[2] - Buscar Usuario");
        System.out.println("[3] - Cadastrar Usuario");
        System.out.println("[4] - Cadastrar Administrador");
        System.out.println("[5] - Atualizar Usuario");
        System.out.println("[6] - Remover Usuario");
        System.out.println("[7] - Estatisticas");
        System.out.println("[8] - Logout");
        System.out.print("> ");
        opcaoEscolha = scanner.nextInt();

            
        switch (opcaoEscolha) {
            case 1 :
                admin.services.listarUsuario.ListaUsario();
                break;
            case 2 :
                admin.services.buscarUsuario.buscaUsuario();
                break;
            case 3 :
                admin.services.cadastrarUser.cdUser();
                break;
            case 4 :
                admin.services.cadastrarAdmin.cdAdmin();
                break;
            case 5 :
                admin.services.atualizarUser.atUser();
                break;
            case 6 :
                admin.services.removerUser.rmUser();
                break;
            case 7 :
                admin.services.estatisticas.estatistica();
                break;
            case 8 :
                System.out.println("Voltando para o menu...");
                break;
        
            default:
                System.err.println("Digite uma opção valida");
                break;
            }
        } while (opcaoEscolha != 8);                        
    }
}

