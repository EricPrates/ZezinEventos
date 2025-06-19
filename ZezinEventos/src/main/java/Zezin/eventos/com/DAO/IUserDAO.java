package Zezin.eventos.com.DAO;

import Zezin.eventos.com.Model.Usuario.Atracao;
import Zezin.eventos.com.Model.Usuario.Participante;

public interface IUserDAO <C>{
    public C buscarPeloLoginSenha(String login, String senha) throws Exception;
    public C alteraSenha(int id, String senha)throws Exception;

}
