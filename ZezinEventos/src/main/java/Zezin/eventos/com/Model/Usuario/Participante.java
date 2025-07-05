package Zezin.eventos.com.Model.Usuario;

import Zezin.eventos.com.Model.ZezinEventos.Evento;

import javax.sound.midi.MidiEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Participante extends Usuario{
    private Map<Integer, Integer> avaliacoes = new HashMap<>();


    public Participante(int id, String nome, ArrayList<Evento> eventos, String login, String senha) {
        super(id, nome, eventos, login, senha);
    }

    public Participante() {
    }
    public void avaliarEvento(int idEvento, int nota) {
        if (nota < 1 || nota > 5) {
            throw new IllegalArgumentException("Nota deve ser entre 1 e 5");
        }
        avaliacoes.put(idEvento, nota);
    }
    public Integer getAvaliacao(int idEvento) {
        return avaliacoes != null ? avaliacoes.get(idEvento) : null;
    }

    public Map<Integer, Integer> getAvaliacoes() {
        return avaliacoes;
    }
}
