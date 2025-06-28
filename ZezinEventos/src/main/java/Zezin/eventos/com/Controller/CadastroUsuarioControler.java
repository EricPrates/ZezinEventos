package Zezin.eventos.com.Controller;

import Zezin.eventos.com.Model.Usuario.Administrador;
import Zezin.eventos.com.Model.Usuario.Usuario;

import javax.swing.*;

import static Zezin.eventos.com.Controller.PrincipalController.user;

public class CadastroUsuarioControler {

    public void habilitarTelaDeCadastro(JLabel textoAtracao, JComboBox entradaAtracao){
        if(!(user instanceof Administrador)){
            textoAtracao.setVisible(false);
            entradaAtracao.setVisible(false);
        }
    }
}
