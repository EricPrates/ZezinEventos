package Zezin.eventos.com.Model.Usuario;



import Zezin.eventos.com.Model.ZezinEventos.Evento;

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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) throws Exception {
        if(nome == null){
            throw new Exception("O nome não pode ser nulo");
        }
        this.nome = nome;
    }

    public ArrayList<Evento> getEventos() {
        return eventos;
    }

    public void setEventos(ArrayList<Evento> eventos) {
        this.eventos = eventos;
    }
    public void addEventos(Evento evento){
        this.eventos.add(evento);
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
