package Zezin.eventos.com.DAO;

import Zezin.eventos.com.DAO.conexao.ConnectionFactory;
import Zezin.eventos.com.Model.Usuario.Administrador;
import Zezin.eventos.com.Model.Usuario.Administrador;
import Zezin.eventos.com.Model.Usuario.Administrador;
import Zezin.eventos.com.Model.Usuario.Administrador;
import Zezin.eventos.com.Model.ZezinEventos.Evento;
import Zezin.eventos.com.Model.enuns.ELocal;
import Zezin.eventos.com.Model.enuns.EtipoEvento;

import java.sql.*;
import java.util.ArrayList;

import static Zezin.eventos.com.Main.zev;

public class AdministradorDAO implements IGenericsDAO <Administrador, Integer>, IUserDAO <Administrador> {

    public void inserir(Administrador obj) throws Exception {
        if (obj.getNome().isEmpty()) {
            throw new Exception("O nome do Administrador não pode ser nulo");
        }
        Connection c = ConnectionFactory.getConnection();

        String sql = "INSERT INTO administrador (nome, login, senha) VALUES (?,?,md5(?))";

        PreparedStatement pst = c.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

        pst.setString(1, obj.getNome());
        pst.setString(2, obj.getLogin());
        pst.setString(3, obj.getSenha());
        pst.executeUpdate();

        ResultSet rs = pst.getGeneratedKeys();
        if (rs.next()) {
            obj.setId(rs.getInt(1));
        }

    }

    @Override
    public void apagar(Integer id) throws Exception {


        Connection c = ConnectionFactory.getConnection();

        String sql = "DELETE FROM `zezineventos`.`administrador`\n" +
                "WHERE idAdministrador= ? \n";

        PreparedStatement pst = c.prepareStatement(sql);
        pst.setInt(1, id);
        pst.execute();
    }

    @Override
    public void alterar(Administrador administrador) throws Exception {

        Connection c = ConnectionFactory.getConnection();

        String sql = "UPDATE `zezineventos`.`administrador`\n" +
                "SET\n" +
                "`nome` = ?,\n" +
                "`login` = ?\n" +
                "WHERE `idAdministrador` = ?";

        PreparedStatement pst = c.prepareStatement(sql);

        pst.setString(1, administrador.getNome());
        pst.setString(2, administrador.getLogin());
        pst.setInt(3, administrador.getId());

        pst.executeUpdate();

        String sqlEve = "UPDATE evento SET idAdministrador = ? WHERE idEvento = ?";

        PreparedStatement pstEv = c.prepareStatement(sqlEve);


        for (Evento evento : administrador.getEventos()) {
            pstEv.setInt(1, administrador.getId());
            pstEv.setInt(2, evento.getId());
            pstEv.executeUpdate();
        }

    }

    @Override
    public ArrayList buscarTodos() throws Exception {

        Connection c = ConnectionFactory.getConnection();
        String sql = "SELECT `administrador`.`idAdministrador`,\n" +
                "    `administrador`.`nome`,\n" +
                "    `administrador`.`login`,\n" +
                "    `administrador`.`senha`\n" +
                "FROM `zezineventos`.`administrador` ";

        ArrayList<Administrador> lista = new ArrayList<>();
        PreparedStatement pst = c.prepareStatement(sql);

        ResultSet rs = pst.executeQuery();
        while (rs.next()) {

            Administrador administrador = new Administrador();
            administrador.setId(rs.getInt(1));
            administrador.setNome(rs.getString(2));
            administrador.setLogin(rs.getString(3));
            administrador.setSenha(rs.getString(4));
            lista.add(administrador);
            ArrayList<Evento> eventos = carregarEventos(administrador);

            administrador.setEventos(eventos);

        }
        return lista;
    }

    @Override
    public Administrador buscarPelaChave(Integer id) throws Exception {

        Connection c = ConnectionFactory.getConnection();

        String sql = "SELECT a.idAdministrador, a.nome, a.login, a.senha \n" +
                " FROM administrador a \n" +
                " WHERE a.idAdministrador = ?";

        PreparedStatement pst = c.prepareStatement(sql);
        pst.setInt(1, id);

        ResultSet rs = pst.executeQuery();

        if (!rs.next()) {
            return null;
        }
        Administrador adm = new Administrador();
        adm.setId(rs.getInt("idAdministrador"));
        adm.setNome(rs.getString("nome"));
        adm.setLogin(rs.getString("login"));
        adm.setSenha(rs.getString("senha"));

        ArrayList<Evento> eventos = carregarEventos(adm);
        adm.setEventos(eventos);

        return adm;

    }

    @Override
    public Administrador buscarPeloLoginSenha(String login, String senha) throws Exception {
        Connection c = ConnectionFactory.getConnection();


        String sql = "SELECT `administrador`.`idAdministrador`,\n" +
                "    `administrador`.`nome`,\n" +
                "    `administrador`.`senha`,\n" +
                "    `administrador`.`login`\n" +
                "FROM `zezineventos`.`administrador`\n" +
                "WHERE login = ? and senha = md5(?);\n";

        PreparedStatement pst = c.prepareStatement(sql);
        pst.setString(1, login);
        pst.setString(2, senha);
        ResultSet rs = pst.executeQuery();

        if (!rs.next()) {
            return null;
        }
        Administrador administrador = new Administrador();
        administrador.setId(rs.getInt(1));
        administrador.setNome(rs.getString(2));
        administrador.setLogin(rs.getString(3));
        administrador.setSenha(rs.getString("senha"));
        ArrayList<Evento> eventos = carregarEventos(administrador);

        administrador.setEventos(eventos);

        return administrador;
    }

    public ArrayList<Evento> carregarEventos(Administrador adm) throws Exception {
        Connection c = ConnectionFactory.getConnection();

        String sqlEventos = "SELECT idEvento, nome, tipoEvento, ELocal, dataHora, vagas " +
                "FROM evento " +
                "WHERE idAdministrador = ?";

        PreparedStatement pstEv = c.prepareStatement(sqlEventos);
        pstEv.setInt(1, adm.getId());

        ResultSet rse = pstEv.executeQuery();
        ArrayList<Evento> listaEventos = new ArrayList<>();

        while (rse.next()) {
            Evento evento = new Evento();
            evento.setId(rse.getInt("idEvento"));
            evento.setNome(rse.getString("nome"));
            evento.setTipo(EtipoEvento.valueOf(rse.getString("tipoEvento")));
            evento.setLocal(ELocal.valueOf(rse.getString("ELocal")));
            evento.setDataHora(rse.getTimestamp("dataHora").toLocalDateTime());
            evento.setVagas(rse.getInt("vagas"));
            EventoDAO eventoDAO = new EventoDAO();
            evento.setAtracoes(eventoDAO.carregarAtracoes(evento.getId()));
            evento.setParticipantes(eventoDAO.carregarParticipantes(evento.getId()));

            evento.setAdm(adm);

            listaEventos.add(evento);
        }

        return listaEventos;
    }

    @Override
    public Administrador alteraSenha(int id, String senha) throws Exception {
        Connection c = ConnectionFactory.getConnection();

        String sql = "UPDATE Administrador\n " +
                "SET\n " +
                "`senha` = md5(?) " +
                "WHERE `idAdministrador` = ?;";

        PreparedStatement pst = c.prepareStatement(sql);
        pst.setString(1, senha);
        pst.setInt(2, id);

        pst.execute();

        return buscarPelaChave(id);
    }

    public static void main(String[] args) throws Exception {
            try {
                Administrador novoAdmin = new Administrador();
                novoAdmin.setNome("Eric");
                novoAdmin.setLogin("ericP");
                novoAdmin.setSenha("senha123");
                novoAdmin.setEventos(new ArrayList<>());
                AdministradorDAO adminDAO = new AdministradorDAO();

                System.out.println("Administrador cadastrado com sucesso! ID: " + novoAdmin.getId());
                adminDAO.inserir(novoAdmin);
            } catch (Exception e){
                    e.getMessage();
            }
        }

}

