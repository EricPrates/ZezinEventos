package Zezin.eventos.com.Controller;

import Zezin.eventos.com.Model.Usuario.Administrador;
import Zezin.eventos.com.Model.Usuario.Atracao;
import Zezin.eventos.com.Model.Usuario.Participante;
import Zezin.eventos.com.Model.Usuario.Usuario;

import javax.swing.*;

import static Zezin.eventos.com.Controller.PrincipalController.user;

public class CadastroUsuarioControler {

    public void habilitarTelaDeCadastro(Usuario usuario,JLabel textoAtracao, JComboBox entradaAtracao, JLabel textoPrecoAtracao, JTextField entradaDePreco, JLabel textoLocal, JComboBox BoxElocal, JLabel textoTipoEvento, JComboBox entradaTipoEvento, JLabel textoData, JTextField textoEntradadata, JLabel textoHorário, JTextField entradaHorário, JLabel TextoIdAdministrador, JTextField entradaIdAdministrador ){
        if(usuario instanceof Atracao || user instanceof Administrador){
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

        if(usuario instanceof Participante && !(user instanceof Administrador)){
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

}
