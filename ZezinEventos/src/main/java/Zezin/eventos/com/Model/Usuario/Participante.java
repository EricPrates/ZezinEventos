package Zezin.eventos.com.Model.Usuario;

import Zezin.eventos.com.Model.ZezinEventos.Evento;

import java.util.ArrayList;

public class Participante extends Usuario{
    public Participante(int id, String nome, ArrayList<Evento> eventos, String login, String senha) {
        super(id, nome, eventos, login, senha);
    }

    public Participante() {
    }
}
