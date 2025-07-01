package Zezin.eventos.com.Controller;

import Zezin.eventos.com.DAO.AdministradorDAO;
import Zezin.eventos.com.DAO.AtracaoDAO;
import Zezin.eventos.com.DAO.ParticipanteDAO;
import Zezin.eventos.com.Model.Usuario.Usuario;

public class LoginController {
    public Usuario verificaLogin(String login, String senha) throws Exception {
        if (login == null || login.isEmpty() || senha == null || senha.isEmpty()  ){
            throw new Exception("Login e senha não pode ser vazios");
        }
        if (senha.length() < 5){
            throw new Exception("A senha deve possuir ao menos 5 caractéres");

        }

        Usuario usuario = new ParticipanteDAO().buscarPeloLoginSenha(login, senha);

        if (usuario == null){
            usuario = new AdministradorDAO().buscarPeloLoginSenha(login, senha);
        }
        if(usuario == null){
            usuario = new AtracaoDAO().buscarPeloLoginSenha(login, senha);
        }
        return usuario;

    }
    public boolean verificarExistenciaDeLoginSenha(String login, String senha) throws Exception {
        if (login == null || login.isEmpty() || senha == null || senha.isEmpty()  ){
            throw new Exception("Login e senha não pode ser vazios");
        }
        if (senha.length() < 5){
            throw new Exception("A senha deve possuir ao menos 5 caractéres");

        }

        if ((new ParticipanteDAO().buscarPeloLoginSenha(login, senha) == null) &&(new AdministradorDAO().buscarPeloLoginSenha(login, senha) == null) &&(new AtracaoDAO().buscarPeloLoginSenha(login, senha) == null))
            {
                return true;
            }
        else return false;
    }

}
