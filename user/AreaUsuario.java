package user;
import java.util.Scanner;
import sistema.Sistema;

public class AreaUsuario {
    public static void menuUsuario() {
        Scanner scanner = new Scanner(System.in);
        
        int opcaoEscolha;

        do {        
        System.out.println("Olá! Escolha uma das opções abaixo");
        System.out.println("[1] - Ver Perfil");
        System.out.println("[2] - Alterar Nome");
        System.out.println("[3] - Alterar Senha");
        System.out.println("[4] - Excluir Conta");
        System.out.println("[5] - Logout");
        System.out.print("> ");
        opcaoEscolha = scanner.nextInt();

        switch (opcaoEscolha) {
            case 1 :
                user.services.verPerfil.mostrarPerfil(Sistema.usuarioLogado);
                break;

            case 2 :
                user.services.alterarNome.alterar(Sistema.usuarioLogado);
                break;

            case 3 :
                user.services.alterarSenha.alterar(Sistema.usuarioLogado);
                break;

            case 4 :
                user.services.excluirConta.excluir(Sistema.usuarioLogado);
                break;

            case 5 :
                System.out.println("Voltando para o menu...");
                break;
            default:
                System.err.println("Digite uma opção valida");
                break;
            } 
        } while (opcaoEscolha != 5);
    }
}

