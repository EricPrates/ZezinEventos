package Zezin.eventos.com.DAO;

import Zezin.eventos.com.DAO.conexao.ConnectionFactory;
import Zezin.eventos.com.Model.Usuario.Atracao;
import Zezin.eventos.com.Model.Usuario.Participante;
import Zezin.eventos.com.Model.Usuario.Participante;
import Zezin.eventos.com.Model.ZezinEventos.Evento;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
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

    public boolean verificaValidadeId(Integer id) {
        int idMaior = 0;
        for (Evento ev : zev.getEventos()) {
            for (Participante participante : ev.getParticipantes()) {
                if (participante.getId() > idMaior) {
                    idMaior = participante.getId();
                }
            }
        }
        return id <= idMaior;
    }

    @Override
    public void apagar(Integer id) throws Exception {
        if (!verificaValidadeId(id)) {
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
                "`nome` = ?,\n" +
                "`login` = ?,\n" +
                // "`senha` = ?\n" +
                "WHERE `idParticipante` = ?";

        PreparedStatement pst = c.prepareStatement(sql);

        pst.setString(1, obj.getNome());
        pst.setString(2, obj.getLogin());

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
            p.setNome(rs.getString(2));
            p.setLogin(rs.getString(3));
            p.setSenha(rs.getString(4));
            lista.add(p);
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