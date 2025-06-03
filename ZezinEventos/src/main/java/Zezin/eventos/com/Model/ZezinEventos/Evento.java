package Zezin.eventos.com.Model.ZezinEventos;

import Zezin.eventos.com.Model.Usuario.Palestrante;
import Zezin.eventos.com.Model.Usuario.Participante;
import Zezin.eventos.com.Model.enuns.ELocal;
import Zezin.eventos.com.Model.enuns.EtipoEvento;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Evento {
    private int id;
    private String nome;
    private EtipoEvento tipo;
    private ELocal Local;
    private LocalDateTime dataHora;
    private ArrayList<Palestrante> palestrante;
    private ArrayList<Participante> participantes;
    private int vagas;

    public Evento(int id, String nome, EtipoEvento tipo, ELocal local, LocalDateTime dataHora, ArrayList<Palestrante> palestrante, ArrayList<Participante> participantes, int vagas) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        Local = local;
        this.dataHora = dataHora;
        this.palestrante = palestrante;
        this.participantes = participantes;
        this.vagas = vagas;
    }

    public Evento() {
        participantes = new ArrayList<>();
        palestrante = new ArrayList<>();
    }
}
