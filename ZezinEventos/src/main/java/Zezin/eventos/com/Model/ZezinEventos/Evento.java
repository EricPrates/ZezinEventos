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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public EtipoEvento getTipo() {
        return tipo;
    }

    public void setTipo(EtipoEvento tipo) {
        this.tipo = tipo;
    }

    public ELocal getLocal() {
        return Local;
    }

    public void setLocal(ELocal local) {
        Local = local;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public ArrayList<Palestrante> getPalestrante() {
        return palestrante;
    }

    public void setPalestrante(ArrayList<Palestrante> palestrante) {
        this.palestrante = palestrante;
    }

    public ArrayList<Participante> getParticipantes() {
        return participantes;
    }

    public void setParticipantes(ArrayList<Participante> participantes) {
        this.participantes = participantes;
    }

    public int getVagas() {
        return vagas;
    }

    public void setVagas(int vagas) {
        this.vagas = vagas;
    }
}
