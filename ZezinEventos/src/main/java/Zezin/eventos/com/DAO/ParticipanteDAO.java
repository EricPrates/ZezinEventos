package Zezin.eventos.com.DAO;

import Zezin.eventos.com.DAO.conexao.ConnectionFactory;
import Zezin.eventos.com.Model.Usuario.Administrador;
import Zezin.eventos.com.Model.Usuario.Atracao;
import Zezin.eventos.com.Model.Usuario.Participante;
import Zezin.eventos.com.Model.Usuario.Participante;
import Zezin.eventos.com.Model.ZezinEventos.Evento;
import Zezin.eventos.com.Model.enuns.EtipoEvento;
import com.sun.source.tree.WhileLoopTree;


import java.sql.*;
import java.util.ArrayList;

import static Zezin.eventos.com.Main.zev;

public class ParticipanteDAO implements IGenericsDAO <Participante, Integer>, IUserDAO <Participante> {
    @Override
    public void inserir(Participante obj) throws Exception {
        if (obj.getNome().isEmpty()) {
            throw new Exception("O nome do Participante não pode ser nulo");
        }
        Connection c = ConnectionFactory.getConnection();

        String sql = "INSERT INTO `zezineventos`.`participante`\n" +
                "(`nome`,\n" +
                "`login`,\n" +
                "`senha`)\n" +
                "VALUES\n" +
                "(?,?,md5(?)) ";

        PreparedStatement pst = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        pst.setString(1, obj.getNome());
        pst.setString(2, obj.getLogin());
        pst.setString(3, obj.getSenha());

        pst.execute();

        int cod;

        try (ResultSet generatedKeys = pst.getGeneratedKeys()) {
            if (generatedKeys.next()) {
                cod = generatedKeys.getInt(1);
            } else {
                throw new Exception("Falha ao obter o ID do participante");
            }
        }

        String sqlAtracaoEvento =  "INSERT INTO evento_participante (idEvento, idParticipante" +
                ") VALUES (?, ?)";;

        PreparedStatement pstEA = c.prepareStatement(sqlAtracaoEvento);

        for(Evento evento : obj.getEventos()){
            pstEA.setInt(1, evento.getId());
            pstEA.setInt(2, cod);
            pstEA.executeUpdate();
        }

    }


    @Override
    public void apagar(Integer id) throws Exception {
        if (id == null) {
            throw new Exception("Informe um id válido");
        }

        Connection c = ConnectionFactory.getConnection();

        String sql = "DELETE FROM `zezineventos`.`participante`\n" +
                "WHERE id = ? \n";

        PreparedStatement pst = c.prepareStatement(sql);
        pst.setInt(1, id);

    }

    @Override
    public void alterar(Participante obj) throws Exception {

        Connection c = ConnectionFactory.getConnection();

        String sql = "UPDATE `zezineventos`.`participante`\n" +
                "SET\n" +
                "`idParticpante` = ?,\n" +
                "`nome` = ?,\n" +
                "`login` = ?,\n" +
                "WHERE `idParticipante` = ?";

        PreparedStatement pst = c.prepareStatement(sql);


        ResultSet rs = pst.executeQuery();
        pst.setInt(1, obj.getId());
        pst.setString(2, obj.getNome());
        pst.setString(3, obj.getLogin());

        String sqlDelParticipanteEEvento = "delete evento_participante where idParticipante = ?";
        ;

        PreparedStatement pstPE = c.prepareStatement(sqlDelParticipanteEEvento);
        pstPE.setInt(1, obj.getId());
        pstPE.executeUpdate();


        String sqlIserirEvento = "INSERT INTO evento_participante (idEvento, idParticipante) VALUES (?, ?)";
        PreparedStatement pstIE = c.prepareStatement(sqlIserirEvento);

        for(Evento evento: obj.getEventos()){
            pstIE.setInt(1,evento.getId());
            pstIE.setInt(2, obj.getId());
            pstIE.executeUpdate();
        }
    }

    @Override
    public ArrayList buscarTodos() throws Exception {

        Connection c = ConnectionFactory.getConnection();
        String sql = "SELECT `participante`.`idParticipante`,\n" +
                "    `participante`.`nome`,\n" +
                "    `participante`.`login`,\n" +
                "    `participante`.`senha`\n" +
                "FROM `zezineventos`.`participante` ";

        ArrayList<Participante> lista = new ArrayList<>();

        PreparedStatement pst = c.prepareStatement(sql);

        ResultSet rs = pst.executeQuery();
        while (rs.next()) {
            Participante p = new Participante();
            p.setId(rs.getInt("particpante.id"));
            p.setNome(rs.getString("participante.nome"));
            p.setLogin(rs.getString("participante.login"));
            p.setSenha(rs.getString("participante.senha"));
            carregarEventos(p.getId());
            lista.add(p);
        }
        return lista;
    }
    public ArrayList <Evento> carregarEventos(int id) throws Exception {
        Connection c = ConnectionFactory.getConnection();

        String sqlEvento = "SELECT e.* FROM evento e \n" +
                "     INNER JOIN evento_participante ep ON e.idEvento = ep.idEvento \n" +
                "     WHERE ep.idParticipante = ?";
        PreparedStatement pst = c.prepareStatement(sqlEvento);
        pst.setInt(1,id);

        ResultSet rs = pst.executeQuery();
        ArrayList <Evento> lista = new ArrayList<>();
        while (rs.next()){
            Evento evento = new Evento();
            evento.setId(rs.getInt("e.idEvento"));
            evento.setNome(rs.getString("e.nome"));
            evento.setTipo(EtipoEvento.valueOf(rs.getString("e.tipoEvento")));
            evento.setDataHora(rs.getTimestamp("e.dataHora").toLocalDateTime());
            Administrador adm = new Administrador();
            adm.setId(rs.getInt("e.idAdministrador"));
            adm = new AdministradorDAO().buscarPelaChave(adm.getId());
            evento.setAdm(adm);
            evento.setAtracoes(new EventoDAO().carregarAtracoes(evento.getId()));
            evento.setParticipantes(new EventoDAO().carregarParticipantes(evento.getId()));
            evento.setVagas(rs.getInt("e.vagas"));
            lista.add(evento);
        }
        return lista;
    }

    @Override
    public Participante buscarPelaChave(Integer id) throws Exception {
        return null;
    }

    @Override
    public Participante buscarPeloLoginSenha(String login, String senha) throws Exception {

        Connection c = ConnectionFactory.getConnection();


        String sql = "SELECT `participante`.`idParticipante`,\n" +
                "    `participante`.`nome`,\n" +
                "    `participante`.`ETipoParticipante`,\n" +
                "    `participante`.`preco`\n" +
                "FROM `zezineventos`.`participante`\n" +
                "WHERE login = ? and senha = ?;\n";

        PreparedStatement pst = c.prepareStatement(sql);

        ResultSet rs = pst.executeQuery();

        if (!rs.next()){
            return null;
        }
        Participante participante = new Participante();

        participante.setId(rs.getInt(1));
        participante.setNome(rs.getString(2));
        //falta o restante

        return participante;
    }

    @Override
    public Participante alteraSenha(int id, String senha) throws Exception {
        Connection c = ConnectionFactory.getConnection();

        String sql= "UPDATE participante\n " +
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