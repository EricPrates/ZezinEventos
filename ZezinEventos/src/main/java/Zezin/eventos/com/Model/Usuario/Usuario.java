package Zezin.eventos.com.Model.Usuario;

import java.util.ArrayList;

public class Usuario {
    private int id;
    private String nome;
    private ArrayList <Evento> eventos;

    public Usuario() {
        eventos = new ArrayList<>();
    }

    public Usuario(int id, String nome, ArrayList<Evento> eventos) {
        this.id = id;
        this.nome = nome;
        this.eventos = eventos;
    }
}
