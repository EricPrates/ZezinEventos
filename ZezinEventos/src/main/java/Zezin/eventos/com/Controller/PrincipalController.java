package Zezin.eventos.com.Controller;

import Zezin.eventos.com.Model.Usuario.Participante;
import Zezin.eventos.com.Model.Usuario.Usuario;

import javax.swing.*;

public class PrincipalController {
    public static Usuario user;

    public void exibirNomeLogado(JLabel saudacaoUsuario){
        if(user == null){
            saudacaoUsuario.setText("Olá");
        }
        saudacaoUsuario.setText("Olá, " + user.getNome());
    }

    public void habilitarMenu(JMenu menuCadastro, JMenu menuParticipante, JMenu menuRelatorios, JMenu menuAtualizarCancelar ){
        if(user instanceof Participante){
            menuCadastro.setVisible(false);
            menuParticipante.setVisible(false);
            menuRelatorios.setVisible(false);
            menuAtualizarCancelar.setVisible(false);
        }
    }
}
