package Zezin.eventos.com.DAO;

import Zezin.eventos.com.DAO.conexao.ConnectionFactory;
import Zezin.eventos.com.Model.Usuario.Administrador;
import Zezin.eventos.com.Model.Usuario.Atracao;
import Zezin.eventos.com.Model.ZezinEventos.Evento;
import Zezin.eventos.com.Model.enuns.ELocal;
import Zezin.eventos.com.Model.enuns.EtipoEvento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import static Zezin.eventos.com.Main.zev;

public class EventoDAO implements IGenericsDAO<Evento, Integer> {
    @Override
    public void inserir(Evento obj) throws Exception {
        if(obj.getNome().isEmpty()){
            throw new Exception("O nome do Evento não pode ser nulo");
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
    public void inserirAtracoes(Evento evento) throws Exception {

        Connection c = ConnectionFactory.getConnection();

        if(!verificaValidadeId(evento.getId())){
            throw new Exception("Informe um id Válido");
        }

        String sqlAtracaoEvento =  "INSERT INTO evento_atracao (idEvento, idAtracao) VALUES (?, ?)";;

        PreparedStatement pstEA = c.prepareStatement(sqlAtracaoEvento);

        for(Atracao atr : evento.getAtracoes()){
            pstEA.setInt(1, evento.getId());
            pstEA.setInt(2, atr.getId());
            pstEA.executeUpdate();
        }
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

    }

    @Override
    public ArrayList<Evento> buscarTodos() throws Exception {

        Connection c = ConnectionFactory.getConnection();

        String sql = "select evento.*, administrador.*\n" +
                "from evento inner join administrador on \n" +
                "evento.idAdministrador = administrador.idAdministrador";


        ArrayList <Evento> eventos;
        PreparedStatement pst = c.prepareStatement(sql);

        ResultSet rs = pst.executeQuery();

        ArrayList <Evento> lista = new ArrayList<>();
        while (rs.next()){
            Evento evento = new Evento();
            evento.setTipo(EtipoEvento.valueOf(rs.getString("evento.tipoEvento")));
            evento.setNome(rs.getString("evento.nome"));
            evento.setLocal(ELocal.valueOf(rs.getString("evento.ELocal")));
            evento.setDataHora(rs.getTimestamp("evento.dataHora").toLocalDateTime());
            evento.setVagas(rs.getInt("evento.vagas"));

            Administrador adm = new Administrador();
            adm.setId(rs.getInt("administrador.idAdministrador"));
            adm.setLogin(rs.getString("administrador.login"));
            adm.setSenha(rs.getString("administrador.senha"));
            adm.setNome(rs.getString("administrador.nome"));

            evento.setAdm(adm);
            lista.add(evento);
        }
        return lista;
    }

    @Override
    public Evento buscarPelaChave(Integer id) throws Exception {
        return null;
    }
}
