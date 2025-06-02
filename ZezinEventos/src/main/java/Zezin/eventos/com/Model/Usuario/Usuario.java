package Zezin.eventos.com.Model.Usuario;

import Zezin.eventos.com.Model.Evento;

import java.util.ArrayList;

public class Usuario {
    private int id;
    private String nome;
    private ArrayList <Evento> eventos;
    private String login;
    private String senha;

    public Usuario() {
        eventos = new ArrayList<>();
    }

    public Usuario(int id, String nome, ArrayList<Evento> eventos, String login, String senha) {
        this.id = id;
        this.nome = nome;
        this.eventos = eventos;
        this.login = login;
        this.senha = senha;
    }
}
