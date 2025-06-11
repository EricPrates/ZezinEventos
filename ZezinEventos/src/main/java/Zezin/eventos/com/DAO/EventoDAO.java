package Zezin.eventos.com.DAO;

import Zezin.eventos.com.DAO.conexao.ConnectionFactory;
import Zezin.eventos.com.Model.Usuario.Atracao;
import Zezin.eventos.com.Model.ZezinEventos.Evento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;

import static Zezin.eventos.com.Main.zev;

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
        pst.setObject(5, obj.getDataHora().toString());
        pst.setInt(6, obj.getVagas());
        pst.setInt(7, obj.getAdm().getId());
        pst.execute();
    }
    public boolean verificaValidadeId(Integer id){
        int idMaior = 0;
        for(Evento ev : zev.getEventos()){
            for(Atracao atracao: ev.getAtracoes()){
                if(atracao.getId() > idMaior ){
                    idMaior = atracao.getId();
                }
            }
        }
        return id <= idMaior;
    }

    @Override
    public void apagar(Integer id) throws Exception {
        if(!verificaValidadeId(id)){
            throw new Exception("Informe um id válido");
        }

        Connection c = ConnectionFactory.getConnection();

        String sql = "DELETE FROM `zezineventos`.`evento`\n" +
                "WHERE id = ? \n";

        PreparedStatement pst = c.prepareStatement(sql);
        pst.setInt(1,id);


    }

    @Override
    public void alterar(Evento obj) throws Exception {
        Connection c = ConnectionFactory.getConnection();

        String sql = "UPDATE `zezineventos`.`evento`\n" +
                "SET\n" +
                "`tipoEvento` = ?,\n" +
                "`nome` = ?,\n" +
                "`ELocal` = ?,\n" +
                "`dataHora` = ?,\n" +
                "`vagas` = ?,\n" +
                "`idAdministrador` = ?\n" +
                "WHERE `idEvento` = ?;";

        PreparedStatement pst = c.prepareStatement(sql);

        pst.setString(1,obj.getTipo().toString());
        pst.setString(2,obj.getNome());
        pst.setString(3, obj.getLocal().toString());
        pst.setObject(4, obj.getDataHora());
        pst.setInt(5, obj.getVagas());
        pst.setInt(6, obj.getAdm().getId());
        pst.execute();

        String sqlDelParticipantes = "DELETE FROM evento_participante WHERE idEvento = ?";

        PreparedStatement pstDeletarParticipantes = c.prepareStatement(sqlDelParticipantes);
        pstDeletarParticipantes.setInt(1, obj.getId());
        pst.execute();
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
