package Zezin.eventos.com.Model;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Evento {
    private String nome;
    private EtipoEvento tipo;
    private ELocal Local;
    private LocalDateTime data;
    private Palestrante palestrante;
    private ArrayList<Participante> participantes;
}
