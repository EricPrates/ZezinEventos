package Zezin.eventos.com.DAO;

import Zezin.eventos.com.DAO.conexao.ConnectionFactory;
import Zezin.eventos.com.Model.Usuario.Administrador;
import Zezin.eventos.com.Model.Usuario.Administrador;
import Zezin.eventos.com.Model.Usuario.Administrador;
import Zezin.eventos.com.Model.Usuario.Administrador;
import Zezin.eventos.com.Model.ZezinEventos.Evento;
import Zezin.eventos.com.Model.enuns.ELocal;
import Zezin.eventos.com.Model.enuns.EtipoEvento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;

import static Zezin.eventos.com.Main.zev;

public class AdministradorDAO implements IGenericsDAO <Administrador, Integer>, IUserDAO <Administrador> {

    public void inserir(Administrador obj) throws Exception {
        if(obj.getNome().isEmpty()){
            throw new Exception("O nome do Administrador não pode ser nulo");
        }
        Connection c = ConnectionFactory.getConnection();

        String sql = "INSERT INTO `zezineventos`.`administrador`\n" +
                "(`nome`,\n" +
                "`login`,\n" +
                "`senha`)\n" +
                "VALUES\n" +
                "(?,?,md5(?)) ";

        PreparedStatement pst = c.prepareStatement(sql);

        pst.setString(1, obj.getNome());
        pst.setString(2, obj.getLogin());
        pst.setString(3, obj.getSenha());

        pst.execute();
    }
    public boolean verificaValidadeId(Integer id){
        int idMaior = 0;
        for(Evento ev : zev.getEventos()){
            if(ev.getAdm().getId() < idMaior){
                idMaior = ev.getAdm().getId();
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

        String sql = "DELETE FROM `zezineventos`.`administrador`\n" +
                "WHERE id= ? \n";

        PreparedStatement pst = c.prepareStatement(sql);
        pst.setInt(1,id);

    }

    @Override
    public void alterar(Administrador obj) throws Exception {

        Connection c = ConnectionFactory.getConnection();

        String sql = "UPDATE `zezineventos`.`administrador`\n" +
                "SET\n" +
                "`nome` = ?,\n" +
                "`login` = ?,\n" +
                // "`senha` = ?\n" +
                "WHERE `idAdministrador` = ?";

        PreparedStatement pst = c.prepareStatement(sql);

        pst.setString(1,obj.getNome());
        pst.setString(2,obj.getLogin());

    }

    @Override
    public ArrayList buscarTodos() throws Exception {

        Connection c = ConnectionFactory.getConnection();
        String sql = "SELECT `administrador`.`idAdministrador`,\n" +
                "    `administrador`.`nome`,\n" +
                "    `administrador`.`login`,\n" +
                "    `administrador`.`senha`\n" +
                "FROM `zezineventos`.`administrador` ";

        ArrayList <Administrador> lista = new ArrayList<>();
        PreparedStatement pst = c.prepareStatement(sql);

        ResultSet rs = pst.executeQuery();
        while (rs.next()){
            Administrador administrador = new Administrador();
            administrador.setNome(rs.getString(2));
            administrador.setLogin(rs.getString(3));
            administrador.setSenha(rs.getString(4));
            lista.add(administrador);
        }
        return lista;
    }

    @Override
    public Administrador buscarPelaChave(Integer id) throws Exception {
        if(!verificaValidadeId(id) || id <= 0){
            throw new Exception("Digite um id Válido");
        }

        Connection c = ConnectionFactory.getConnection();

        String sql = "select administrador.*, evento.*\n" +
                "from administrador inner join evento\n" +
                "where administrador.idAdministrador = ?";

        PreparedStatement pst = c.prepareStatement(sql);
        pst.setInt(1, id);

        ResultSet rs = pst.executeQuery();

        if(!rs.next()){
            return null;
        }
        Administrador adm = new Administrador();
        Evento evento = new Evento();

        adm.setNome(rs.getString("nome"));
        adm.setLogin(rs.getString("login"));
        adm.setSenha(rs.getString("senha"));

        evento.setId(rs.getInt("evento.idEvento"));
        EventoDAO eventoDAO = new EventoDAO();
        evento = eventoDAO.buscarPelaChave(evento.getId());
        adm.addEventos(evento);

        evento.setAdm(adm);

        return adm;
    }

    @Override
    public Administrador buscarPeloLoginSenha(String login, String senha)throws Exception {
        Connection c = ConnectionFactory.getConnection();


        String sql = "SELECT `administrador`.`idAdministrador`,\n" +
                "    `administrador`.`nome`,\n" +
                "    `administrador`.`login`,\n" +
                "FROM `zezineventos`.`administrador`\n" +
                "WHERE login = ? and senha = md5(?);\n";

        PreparedStatement pst = c.prepareStatement(sql);
        pst.setString(1, login);
        pst.setString(2, senha);
        ResultSet rs = pst.executeQuery();

        if (!rs.next()){
            return null;
        }
        Administrador administrador = new Administrador();
        administrador.setId(rs.getInt(1));
        administrador.setNome(rs.getString(2));
        administrador.setLogin(rs.getString(3));

        String sqlEventos = "select evento.id from evento\n" +
                "inner join administrador on administrador.idEvento = evento.idEvento\n" +
                "where administrador.idAdministrador = ?";

        PreparedStatement pstEv = c.prepareStatement(sqlEventos);
        pstEv.setInt(1, administrador.getId());
        ResultSet rse = pstEv.executeQuery();

        ArrayList <Evento> eventos = new ArrayList<>();
        while (rse.next()) {
            Evento evento = null;
            evento.setId(rse.getInt("evento.idEvento"));
           evento = new EventoDAO().buscarPelaChave(evento.getId());
           if(evento != null) {
               evento.setAdm(administrador);
               administrador.addEventos(evento);
           }
           administrador.setEventos(eventos);
        }
        return administrador;
    }


    @Override
    public Administrador alteraSenha(int id, String senha)throws Exception {
        Connection c = ConnectionFactory.getConnection();

        String sql= "UPDATE Administrador\n " +
                "SET\n " +
                "`senha` = md5(?) " +
                "WHERE `id` = ?;";

        PreparedStatement pst = c.prepareStatement(sql);
        pst.setString(1, senha);
        pst.setInt(2, id);

        pst.execute();

        return buscarPelaChave(id);
    }
}

