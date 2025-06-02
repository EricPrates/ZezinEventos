package Zezin.eventos.com.Model;

import Zezin.eventos.com.Model.Usuario.Palestrante;
import Zezin.eventos.com.Model.Usuario.Participante;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Evento {
    private int id;
    private String nome;
    private EtipoEvento tipo;
    private ELocal Local;
    private LocalDateTime data;
    private ArrayList<Palestrante> palestrante;
    private ArrayList<Participante> participantes;

    public Evento(int id, String nome, EtipoEvento tipo, ELocal local, LocalDateTime data, ArrayList<Palestrante> palestrante, ArrayList<Participante> participantes) {
        this.nome = nome;
        this.tipo = tipo;
        Local = local;
        this.data = data;
        this.palestrante = palestrante;
        this.participantes = participantes;
        this.id = id;
    }

    public Evento() {
        participantes = new ArrayList<>();
        palestrante = new ArrayList<>();
    }
}
