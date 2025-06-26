package Zezin.eventos.com.Controller;

import Zezin.eventos.com.Model.Usuario.Usuario;

import javax.swing.*;

public class PrincipalController {
    public static Usuario user;

    public void exibirNomeLogado(JLabel saudacaoUsuario){
        saudacaoUsuario.setText("Olá, " + user.getNome());
    }

    public void habilitarMenu(JMenu menuCadastro, JMenu menuParticipant, JMenu menuRelatorios ){

    }
}
