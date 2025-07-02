package Zezin.eventos.com.Controller;

import Zezin.eventos.com.Model.Usuario.Administrador;
import Zezin.eventos.com.Model.Usuario.Atracao;
import Zezin.eventos.com.Model.Usuario.Participante;
import Zezin.eventos.com.Model.Usuario.Usuario;
import Zezin.eventos.com.Model.ZezinEventos.Evento;
import Zezin.eventos.com.View.ViewCadastroUsuario;
import Zezin.eventos.com.View.ViewPrincipal;

import javax.swing.*;

import java.awt.*;

import static Zezin.eventos.com.Controller.PrincipalController.user;

public class CadastroUsuarioControler {

    public void habilitarTelaDeCadastro( Usuario usuario,JLabel textoAtracao, JComboBox entradaAtracao, JLabel textoPrecoAtracao, JTextField entradaDePreco, JLabel textoLocal, JComboBox BoxElocal, JLabel textoTipoEvento, JComboBox entradaTipoEvento, JLabel textoData, JTextField textoEntradadata, JLabel textoHorário, JTextField entradaHorário, JLabel TextoIdAdministrador, JTextField entradaIdAdministrador ){
        if(usuario instanceof Atracao){
            textoLocal.setVisible(false);
            BoxElocal.setVisible(false);
            textoTipoEvento.setVisible(false);
            entradaTipoEvento.setVisible(false);
            textoData.setVisible(false);
            textoEntradadata.setVisible(false);
            textoHorário.setVisible(false);
            entradaHorário.setVisible(false);
            TextoIdAdministrador.setVisible(false);
            entradaIdAdministrador.setVisible(false);

        }

        if(usuario instanceof Participante || usuario instanceof Administrador){
            textoAtracao.setVisible(false);
            entradaAtracao.setVisible(false);
            textoPrecoAtracao.setVisible(false);
            entradaDePreco.setVisible(false);
            textoLocal.setVisible(false);
            BoxElocal.setVisible(false);
            textoTipoEvento.setVisible(false);
            entradaTipoEvento.setVisible(false);
            textoData.setVisible(false);
            textoEntradadata.setVisible(false);
            textoHorário.setVisible(false);
            entradaHorário.setVisible(false);
            TextoIdAdministrador.setVisible(false);
            entradaIdAdministrador.setVisible(false);

        }

    }


    public void habilitarTelaDeCadastro(JLabel textoEventoID, JTextField entradaEventoId, Evento evento, JLabel textoSenha, JPasswordField entradaSenha, JLabel textoLogin, JTextField entradaLogin, JLabel textoAtracao, JComboBox<String> entradaAtracao, JLabel textoPrecoAtracao, JTextField entradaDePreco) {
        textoLogin.setVisible(false);
        entradaLogin.setVisible(false);
        textoAtracao.setVisible(false);
        entradaAtracao.setVisible(false);
        textoPrecoAtracao.setVisible(false);
        entradaDePreco.setVisible(false);
        textoSenha.setVisible(false);
        entradaSenha.setVisible(false);
        entradaEventoId.setVisible(false);
        textoEventoID.setVisible(false);
    }
}
