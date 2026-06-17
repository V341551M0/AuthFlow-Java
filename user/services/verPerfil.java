package user.services;

import model.Usuario;

public class verPerfil {
    public static void mostrarPerfil(Usuario u) {
        System.out.println("\n--- Seu Perfil ---");
        System.out.println("ID: " + u.getId());
        System.out.println("Nome: " + u.getNome());
        System.out.println("Tipo: " + u.getTipo());
    }
}