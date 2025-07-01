package Zezin.eventos.com.Controller;

import Zezin.eventos.com.DAO.AdministradorDAO;
import Zezin.eventos.com.DAO.AtracaoDAO;
import Zezin.eventos.com.DAO.EventoDAO;
import Zezin.eventos.com.DAO.ParticipanteDAO;
import Zezin.eventos.com.Model.Usuario.Administrador;
import Zezin.eventos.com.Model.Usuario.Atracao;
import Zezin.eventos.com.Model.Usuario.Participante;
import Zezin.eventos.com.Model.ZezinEventos.Evento;

import javax.swing.*;
import java.util.ArrayList;

import static Zezin.eventos.com.Controller.PrincipalController.user;

public class ViewEventosController {


    public ArrayList <Evento> listarEventosComVagas() throws Exception {
        ArrayList <Evento> eventosComVagas = new ArrayList<>();
        ArrayList <Evento> eventos = new EventoDAO().buscarTodos();
        for(Evento evento : eventos){
            if(evento.getVagas() > 0){
                eventosComVagas.add(evento);
            }
        }
        return eventosComVagas;
    }


}
