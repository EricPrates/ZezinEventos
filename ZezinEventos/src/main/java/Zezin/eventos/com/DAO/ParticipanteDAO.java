package Zezin.eventos.com.DAO;

import Zezin.eventos.com.DAO.conexao.ConnectionFactory;
import Zezin.eventos.com.Model.Usuario.Administrador;
import Zezin.eventos.com.Model.Usuario.Atracao;
import Zezin.eventos.com.Model.Usuario.Participante;
import Zezin.eventos.com.Model.Usuario.Participante;
import Zezin.eventos.com.Model.ZezinEventos.Evento;
import Zezin.eventos.com.Model.enuns.ELocal;
import Zezin.eventos.com.Model.enuns.ETipoAtracao;
import Zezin.eventos.com.Model.enuns.EtipoEvento;
import com.sun.source.tree.WhileLoopTree;


import java.sql.*;
import java.util.ArrayList;
import java.util.Map;

import static Zezin.eventos.com.Main.zev;

public class ParticipanteDAO implements IGenericsDAO <Participante, Integer>, IUserDAO <Participante> {
    public void salvarAvaliacoes(Participante participante) throws Exception {
        Connection c = ConnectionFactory.getConnection();


        String sqlDelete = "DELETE FROM avaliacoes WHERE idParticipante = ?";
        PreparedStatement pstDelete = c.prepareStatement(sqlDelete);
        pstDelete.setInt(1, participante.getId());
        pstDelete.executeUpdate();

        String sql = "INSERT INTO avaliacoes (idParticipante, idEvento, nota) VALUES (?, ?, ?)";
        PreparedStatement pst = c.prepareStatement(sql);

        for (Map.Entry<Integer, Integer> entry : participante.getAvaliacoes().entrySet()) {
            pst.setInt(1, participante.getId());
            pst.setInt(2, entry.getKey());
            pst.setInt(3, entry.getValue());
            pst.executeUpdate();
        }

    }
    private void carregarAvaliacoes(Participante participante) throws Exception {
        Connection c = ConnectionFactory.getConnection();
        String sql = "SELECT idEvento, nota FROM avaliacoes WHERE idParticipante = ?";

        try (PreparedStatement pst = c.prepareStatement(sql)) {
            pst.setInt(1, participante.getId());
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                participante.avaliarEvento(rs.getInt("idEvento"), rs.getInt("nota"));
            }
        }
    }
    public void associarEventoAParticipante(Participante participante, Evento evento) throws Exception {
        if (participante.getId() == 0) {
            throw new Exception("O participante precisa estar cadastrado no banco");
        }

        Connection c = ConnectionFactory.getConnection();

        String sql = "INSERT INTO evento_participante (idEvento, idParticipante) VALUES (?, ?)";

        try (PreparedStatement pst = c.prepareStatement(sql)) {
            pst.setInt(1, evento.getId());
            pst.setInt(2, participante.getId());

            pst.executeUpdate();
        }
    }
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

        String sqlParticipanteEvento =  "INSERT INTO evento_participante (idEvento, idParticipante" +
                ") VALUES (?, ?)";;

        PreparedStatement pstEA = c.prepareStatement(sqlParticipanteEvento);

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
        pst.execute();
    }

    @Override
    public void alterar(Participante obj) throws Exception {

        Connection c = ConnectionFactory.getConnection();

        String sql = "UPDATE `zezineventos`.`participante`\n" +
                "SET\n" +
                "`nome` = ?,\n" +
                "`login` = ?,\n" +
                "`senha` = ?\n" +
                "WHERE `idParticipante` = ?";

        PreparedStatement pst = c.prepareStatement(sql);

        pst.setString(1, obj.getNome());
        pst.setString(2, obj.getLogin());
        pst.setString(3,obj.getSenha());
        pst.executeUpdate();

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
            p.setId(rs.getInt("idParticipante"));
            p.setNome(rs.getString("nome"));
            p.setLogin(rs.getString("login"));
            p.setSenha(rs.getString("senha"));
            p.setEventos(carregarEventos(p.getId()));
            lista.add(p);
        }
        return lista;
    }
    public ArrayList <Evento> carregarEventos(int id) throws Exception {
        Connection c = ConnectionFactory.getConnection();

        String sqlEvento = "SELECT e.idEvento as eidEvento, e.nome as enome, e.tipoEvento, e.ELocal, e.dataHora, e.vagas " +
                "       FROM evento e INNER JOIN evento_participante ep ON e.idEvento = ep.idEvento \n" +
                "     WHERE ep.idParticipante = ?";
        PreparedStatement pst = c.prepareStatement(sqlEvento);
        pst.setInt(1,id);

        ResultSet rs = pst.executeQuery();
        ArrayList <Evento> lista = new ArrayList<>();
        while (rs.next()){
            Evento evento = new Evento();
            evento.setId(rs.getInt("eidEvento"));
            evento.setNome(rs.getString("enome"));
            evento.setTipo(EtipoEvento.valueOf(rs.getString("tipoEvento")));
            evento.setLocal(ELocal.valueOf(rs.getString("ELocal")));
            evento.setDataHora(rs.getTimestamp("dataHora").toLocalDateTime());
            Administrador adm = new Administrador();
            adm.setId(rs.getInt("idAdministrador"));
            adm = new AdministradorDAO().buscarPelaChave(adm.getId());
            evento.setAdm(adm);
            evento.setAtracoes(new EventoDAO().carregarAtracoes(evento.getId()));
            evento.setParticipantes(new EventoDAO().carregarParticipantes(evento.getId()));
            evento.setVagas(rs.getInt("vagas"));
            lista.add(evento);
        }
        return lista;
    }

    @Override
    public Participante buscarPelaChave(Integer id) throws Exception {
        Connection c = ConnectionFactory.getConnection();

        String sql = "SELECT `participante`.`idParticipante`,\n" +
                "    `participante`.`nome`,\n" +
                "    `participante`.`login`,\n" +
                "    `participante`.`senha`\n" +
                "FROM `zezineventos`.`participante`\n" +
                "WHERE idParticipante = ?";

        PreparedStatement pst = c.prepareStatement(sql);
        pst.setInt(1, id);

        ResultSet rs = pst.executeQuery();

        if(!rs.next()){
            return null;
        }
        Participante participante = new Participante();

        participante.setId(rs.getInt("idParticipante"));
        participante.setNome(rs.getString("nome"));
        participante.setLogin(rs.getString("login"));
        participante.setSenha(rs.getString("senha"));
        carregarAvaliacoes(participante);
        participante.setEventos(carregarEventos(id));
        carregarAvaliacoes(participante);
        return participante;
    }

    @Override
    public Participante buscarPeloLoginSenha(String login, String senha) throws Exception {

        Connection c = ConnectionFactory.getConnection();


        String sql = "SELECT `participante`.`idParticipante`,\n" +
                "    `participante`.`nome`,\n" +
                "    `participante`.`login`,\n" +
                "    `participante`.`senha`\n" +
                "FROM `zezineventos`.`participante`\n" +
                "WHERE login = ? and senha = md5(?)\n";

        PreparedStatement pst = c.prepareStatement(sql);
        pst.setString(1,login);
        pst.setString(2, senha);
        ResultSet rs = pst.executeQuery();

        if (!rs.next()){
            return null;
        }
        Participante participante = new Participante();

        participante.setId(rs.getInt("idParticipante"));
        participante.setNome(rs.getString("nome"));
        participante.setLogin(rs.getString("login"));
        participante.setSenha(rs.getString("senha"));
        return participante;
    }

    @Override
    public Participante alteraSenha(int id, String senha) throws Exception {
        Connection c = ConnectionFactory.getConnection();

        String sql= "UPDATE participante\n " +
                "SET\n " +
                "`senha` = md5(?) " +
                "WHERE `idParticipante` = ?;";

        PreparedStatement pst = c.prepareStatement(sql);
        pst.setString(1, senha);
        pst.setInt(2, id);

        pst.execute();

        return buscarPelaChave(id);
    }

}