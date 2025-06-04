package Zezin.eventos.com.Model.ZezinEventos;

import Zezin.eventos.com.Model.Usuario.Usuario;

import java.util.ArrayList;

public class ZezinEventos {
    private ArrayList <Evento> eventos;
    private ArrayList <Usuario> usuarios;

    public ZezinEventos() {
    }

    public ZezinEventos(ArrayList<Evento> eventos, ArrayList<Usuario> usuarios) {
        this.eventos = eventos;
        this.usuarios = usuarios;
    }

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(ArrayList<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    public ArrayList<Evento> getEventos() {
        return eventos;
    }

    public void setEventos(ArrayList<Evento> eventos) {
        this.eventos = eventos;
    }
}
