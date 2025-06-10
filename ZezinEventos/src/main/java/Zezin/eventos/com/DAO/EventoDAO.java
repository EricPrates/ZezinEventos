package Zezin.eventos.com.DAO;

import Zezin.eventos.com.DAO.conexao.ConnectionFactory;
import Zezin.eventos.com.Model.ZezinEventos.Evento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;

public class EventoDAO implements IGenericsDAO<Evento, Integer> {
    @Override
    public void inserir(Evento obj) throws Exception {
        if(obj.getNome().isEmpty()){
            throw new Exception("O nome do Atracao não pode ser nulo");
        }
        Connection c = ConnectionFactory.getConnection();

        String sql = "INSERT INTO `zezineventos`.`evento`\n" +
                "(`idEvento`,\n" +
                "`tipoEvento`,\n" +
                "`nome`,\n" +
                "`localEvento`,\n" +
                "`dataHora`,\n" +
                "`vagas`,\n" +
                "`idAdministrador`)\n" +
                "VALUES\n" +
                "(?,?,?,?,?,?,?);";

        PreparedStatement pst = c.prepareStatement(sql);

        pst.setString(2, obj.getTipo().toString());
        pst.setString(3, obj.getNome());
        pst.setString(4, obj.getLocal().toString());
        pst.setString(5, obj.getDataHora().toString());
        pst.setInt(6, obj.getVagas());
        pst.setInt(7, obj.getAdm().getId());
        pst.execute();
    }

    @Override
    public void apagar(Integer id) throws Exception {

    }

    @Override
    public void alterar(Evento obj) throws Exception {

    }

    @Override
    public ArrayList<Evento> buscarTodos() throws Exception {
        return null;
    }

    @Override
    public Evento buscarPelaChave(Integer id) throws Exception {
        return null;
    }
}
