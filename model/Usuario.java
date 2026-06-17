package model;
public class Usuario {
public static final String AreaUsuario = null;
private String id;
private String nome; 
private String senha;
private String tipo;

public Usuario(String id, String nome, String senha, String tipo) {
        this.id = id;
        this.nome = nome;
        this.senha = senha;
        this.tipo = tipo;
}

public String getId() { return id; }
public String getNome() { return nome; }
public String getSenha() { return senha; }   
public String getTipo() { return tipo; }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}

