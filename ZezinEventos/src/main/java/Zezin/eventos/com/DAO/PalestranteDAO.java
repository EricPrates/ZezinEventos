package Zezin.eventos.com.DAO;

import Zezin.eventos.com.DAO.conexao.ConnectionFactory;
import Zezin.eventos.com.Model.Usuario.Palestrante;

import java.sql.Connection;
import java.util.ArrayList;

public class PalestranteDAO implements IGenericsDAO <Palestrante, Integer>{
    @Override
    public void inserir(Palestrante obj) throws Exception {
        if(obj.getNome().isEmpty()){
            throw new Exception("O nome do Palestrante não pode ser nulo");
        }
        Connection c = ConnectionFactory.getConnection();


    }

    @Override
    public void apagar(Integer id) throws Exception {

    }

    @Override
    public void alterar(Palestrante obj) throws Exception {

    }

    @Override
    public ArrayList buscarTodos() throws Exception {
        return null;
    }

    @Override
    public Palestrante buscarPelaChave(Integer id) throws Exception {
        return null;
    }

}
