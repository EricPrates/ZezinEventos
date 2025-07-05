package Zezin.eventos.com.Model.ZezinEventos;

import Zezin.eventos.com.Model.Usuario.Administrador;
import Zezin.eventos.com.Model.Usuario.Atracao;
import Zezin.eventos.com.Model.Usuario.Participante;
import Zezin.eventos.com.Model.enuns.ELocal;
import Zezin.eventos.com.Model.enuns.EtipoEvento;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Evento {
    private int id;
    private String nome;
    private EtipoEvento tipo;
    private ELocal local;
    private LocalDateTime dataHora;
    private Administrador adm;
    private ArrayList<Atracao> atracoes;
    private ArrayList<Participante> participantes;
    private int vagas;
    private double media;

    public Evento(int id, String nome, EtipoEvento tipo, ELocal local, LocalDateTime dataHora, Administrador adm, ArrayList<Atracao> atracoes, ArrayList<Participante> participantes) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.local = local;
        this.dataHora = dataHora;
        this.vagas = local.getCapacidade();
        this.adm = adm;
        this.atracoes = atracoes;
        this.participantes = participantes;

    }

    public Evento() {
        participantes = new ArrayList<>();
        atracoes = new ArrayList<>();
    }

    public Evento(String nome, EtipoEvento tipo, ELocal local, LocalDateTime dataHora, Administrador adm, int vagas) {
        this.nome = nome;
        this.tipo = tipo;
        this.local = local;
        this.dataHora = dataHora;
        this.adm = adm;
        this.vagas = vagas;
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
        return local;
    }

    public void setLocalString(String local) {
        switch (local.toUpperCase()) {
            case "PALCOM":
                this.local = ELocal.PALCOM;
                break;
            case "PRAÇA CITICA":
                this.local = ELocal.PRACACITICA;
                break;
            case "PEC":
                this.local = ELocal.PEC;
                break;
            case "TEATRO CENTRAL":
                this.local = ELocal.TEATROCENTRAL;
                break;
            case "CULTUAL":
                this.local = ELocal.CULTUAL;
                break;
            case "MUSAKA":
                this.local = ELocal.MUSIKA;
                break;
            case "DANCE":
                this.local = ELocal.DANCE;
                break;
        }

    }

    public void setLocal(ELocal local) {
        this.local = local;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public ArrayList<Atracao> getAtracoes() {
        return atracoes;
    }

    public void addAtracao(Atracao atracao) {
        this.atracoes.add(atracao);
    }

    public ArrayList<Participante> getParticipantes() {
        return participantes;
    }

    public void addParticipante(Participante participante) {
        this.participantes.add(participante);
    }

    public int getVagas() {
        return vagas;
    }

    public void setVagas(int vagas) {
        this.vagas = local.getCapacidade();
    }

    public void confirmarPresenca(int lugares) {
        vagas -= lugares;
    }

    public void setAtracoes(ArrayList<Atracao> atracoes) {
        this.atracoes = atracoes;
    }

    public void setParticipantes(ArrayList<Participante> participantes) {
        this.participantes = participantes;
    }

    public Administrador getAdm() {
        return adm;
    }

    public void setAdm(Administrador adm) {
        this.adm = adm;
    }

    public double valorTotalDoEvento(double tempoEvento) {
        double precoAtracoes = 0;
        for (Atracao atr : atracoes) {
            precoAtracoes += atr.getPreco();
        }
        return local.getPrecoLocacaoPorHora() * tempoEvento + precoAtracoes;
    }

    public void setTipoString(String tipoEvento) {
        switch (tipoEvento.toUpperCase()) {
            case "PALESTRA":
                this.tipo = EtipoEvento.PALESTRA;
                break;
            case "CURSO":
                this.tipo = EtipoEvento.CURSO;
                break;
            case "OFICINA":
                this.tipo = EtipoEvento.OFICINA;
                break;
            case "FEIRA":
                this.tipo = EtipoEvento.FEIRA;
                break;
            case "SHOW":
                this.tipo = EtipoEvento.SHOW;
                break;

        }
    }

    public void setMediaAvaliacoes(double media) {
        this.media = media;
    }
}