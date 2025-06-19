package Zezin.eventos.com.Model.Usuario;

import Zezin.eventos.com.Model.ZezinEventos.Evento;

import java.util.ArrayList;

public class Administrador extends Usuario{
    public Administrador() {
    }

    public Administrador(int id, String nome, ArrayList<Evento> eventos, String login, String senha) {
        super(id, nome, eventos, login, senha);
    }

}
