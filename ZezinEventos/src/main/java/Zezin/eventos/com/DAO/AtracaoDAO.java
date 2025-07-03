package Zezin.eventos.com.DAO;
import Zezin.eventos.com.DAO.conexao.ConnectionFactory;
import Zezin.eventos.com.Model.Usuario.Atracao;
import Zezin.eventos.com.Model.ZezinEventos.Evento;
import Zezin.eventos.com.Model.enuns.ELocal;
import Zezin.eventos.com.Model.enuns.ETipoAtracao;
import Zezin.eventos.com.Model.enuns.EtipoEvento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import static Zezin.eventos.com.Main.zev;

public class AtracaoDAO implements IGenericsDAO <Atracao, Integer>, IUserDAO <Atracao>{

    public void inserir(Atracao obj) throws Exception {
        if (obj == null) {
            throw new IllegalArgumentException("Objeto Atracao não pode ser nulo");
        }
        if (obj.getNome() == null || obj.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da atração não pode ser vazio");
        }
        if (obj.getLogin() == null || obj.getLogin().trim().isEmpty()) {
            throw new IllegalArgumentException("Login não pode ser vazio");
        }
        if (obj.getSenha() == null || obj.getSenha().trim().isEmpty()) {
            throw new IllegalArgumentException("Senha não pode ser vazia");
        }
        if (obj.getAtracao() == null) {
            throw new IllegalArgumentException("Tipo de atração não pode ser nulo");
        }
        Connection c = ConnectionFactory.getConnection();

        String sql = "INSERT INTO `zezineventos`.`atracao`\n" +
                "(`nome`,\n" +
                "`login`,\n" +
                "`senha`,\n" +
                "`ETipoAtracao`,\n" +
                "`preco`)\n" +
                "VALUES\n" +
                "(?,?,md5(?),?,?)";

        PreparedStatement pst = c.prepareStatement(sql);

        pst.setString(1, obj.getNome());
        pst.setString(2, obj.getLogin());
        pst.setString(3, obj.getSenha());
        pst.setString(4, obj.getAtracao().toString());
        pst.setDouble(5, obj.getPreco());
        pst.execute();

        if(obj.getEventos() != null) {
            inserirEventos(obj);
        }
    }
    public void inserirEventos(Atracao atracao) throws Exception {

        Connection c = ConnectionFactory.getConnection();

        String sqlAtracaoEvento =  "INSERT INTO evento_atracao (idEvento, idAtracao) VALUES (?, ?)";

        PreparedStatement pstEA = c.prepareStatement(sqlAtracaoEvento);

        for(Evento evento : atracao.getEventos()){
            pstEA.setInt(1, evento.getId());
            pstEA.setInt(2, atracao.getId());
            pstEA.executeUpdate();
        }

    }

    @Override
    public void apagar(Integer id) throws Exception {

        Connection c = ConnectionFactory.getConnection();

        String sql = "DELETE FROM `zezineventos`.`atracao`\n" +
                "WHERE idAtracao = ? \n";

        PreparedStatement pst = c.prepareStatement(sql);
        pst.setInt(1,id);
        pst.execute();
    }

    @Override
    public void alterar(Atracao obj) throws Exception {

        Connection c = ConnectionFactory.getConnection();

        String sql = "UPDATE `zezineventos`.`atracao`\n" +
                "SET\n" +
                "`nome` = ?,\n" +
                "`login` = ?,\n" +
                "`preco` = ?,\n" +
                "`ETipoAtracao` = ?\n" +
                "WHERE `idAtracao` = ?";

        PreparedStatement pst = c.prepareStatement(sql);

        pst.setString(1, obj.getNome());
        pst.setString(2, obj.getLogin());
        pst.setDouble(3,obj.getPreco());
        pst.setString(4, obj.getAtracao().toString());
        pst.setInt(5,obj.getId());
        pst.executeUpdate();

        String sqlAtracaoEvento = "DELETE evento_atracao where  idAtracao = ?";
        PreparedStatement pstAE = c.prepareStatement(sqlAtracaoEvento);

        pstAE.setInt(1, obj.getId());
        pstAE.executeUpdate();

        inserirEventos(obj);

    }

    @Override
    public ArrayList<Atracao> buscarTodos() throws Exception {

        Connection c = ConnectionFactory.getConnection();
        String sql = "SELECT `atracao`.`idAtracao`,\n" +
                "    `atracao`.`nome`,\n" +
                "    `atracao`.`login`,\n" +
                "    `atracao`.`senha`,\n" +
                "    `atracao`.`ETipoAtracao`,\n" +
                "    `atracao`.`preco`\n" +
                "FROM `zezineventos`.`atracao` ";



        PreparedStatement pst = c.prepareStatement(sql);
        ArrayList <Atracao> lista = new ArrayList<>();
        ResultSet rs = pst.executeQuery();
        while (rs.next()){
            Atracao atracao = new Atracao();
            atracao.setId(rs.getInt("idAtracao"));
            atracao.setNome(rs.getString("nome"));
            atracao.setLogin(rs.getString("login"));
            atracao.setSenha(rs.getString("senha"));
            atracao.setETipoAtracao(String.valueOf(ETipoAtracao.valueOf(rs.getString("ETipoAtracao"))));
            atracao.setPreco(rs.getDouble("preco"));
            atracao.setEventos(carregarEventos(atracao.getId()));
            lista.add(atracao);
        }
        return lista;
    }

    @Override
    public Atracao buscarPelaChave(Integer id) throws Exception {

           Connection c = ConnectionFactory.getConnection();

            String sql = "SELECT `atracao`.`idAtracao`,\n" +
                    "    `atracao`.`nome`,\n" +
                    "    `atracao`.`login`,\n" +
                    "    `atracao`.`senha`,\n" +
                    "    `atracao`.`ETipoAtracao`,\n" +
                    "    `atracao`.`preco`\n" +
                    "FROM `zezineventos`.`atracao`\n" +
                    "WHERE idAtracao = ?";

            PreparedStatement pst = c.prepareStatement(sql);
            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if(!rs.next()){
                return null;
            }
            Atracao atracao = new Atracao();

            atracao.setPreco(rs.getDouble("preco"));
            atracao.setNome(rs.getString("nome"));
            atracao.setLogin(rs.getString("login"));
            atracao.setSenha(rs.getString("senha"));
            atracao.setETipoAtracao(String.valueOf(ETipoAtracao.valueOf(rs.getString("ETipoAtracao"))));
            atracao.setEventos(carregarEventos(id));
        return atracao;

    }

    @Override
    public Atracao buscarPeloLoginSenha(String login, String senha) throws Exception {

        Connection c = ConnectionFactory.getConnection();


        String sql = "SELECT `atracao`.`idAtracao`,`atracao`.`login`,\n" +
                "`atracao`.`senha`," +
                "    `atracao`.`nome`,\n" +
                "    `atracao`.`ETipoAtracao`,\n" +
                "    `atracao`.`preco`\n" +
                "FROM `zezineventos`.`atracao`\n" +
                "WHERE login = ? and senha = md5(?)\n";

        PreparedStatement pst = c.prepareStatement(sql);
        pst.setString(1,login);
        pst.setString(2,senha);
        ResultSet rs = pst.executeQuery();

        if (!rs.next()){
            return null;
        }
        Atracao atracao = new Atracao();

        atracao.setId(rs.getInt("idAtracao"));
        atracao.setNome(rs.getString("nome"));
        atracao.setETipoAtracao(String.valueOf(ETipoAtracao.valueOf(rs.getString("ETipoAtracao"))));
        atracao.setPreco(rs.getDouble("preco"));
        atracao.setLogin(rs.getString("login"));
        atracao.setSenha(rs.getString("senha"));
        atracao.setEventos(carregarEventos(atracao.getId()));
        return atracao;
    }


    public ArrayList <Evento> carregarEventos(int id) throws SQLException, ClassNotFoundException {
        Connection c = ConnectionFactory.getConnection();

        String sql =  "SELECT e.idEvento, e.nome as enome, e.tipoEvento, e.ELocal, e.dataHora, e.vagas " +
                "FROM evento e INNER JOIN evento_atracao ea ON e.idEvento = ea.idEvento " +
                "WHERE ea.idAtracao = ?";

        PreparedStatement pst = c.prepareStatement(sql);

        pst.setInt(1,id);

        ResultSet rs = pst.executeQuery();
        ArrayList <Evento> lista = new ArrayList<>();
        while (rs.next()){
            Evento evento = new Evento();
            evento.setNome(rs.getString("enome"));
            evento.setId(rs.getInt("idEvento"));
            evento.setTipo(EtipoEvento.valueOf(rs.getString("tipoEvento")));
            evento.setLocal(ELocal.valueOf(rs.getString("ELocal")));
            evento.setDataHora(rs.getTimestamp("dataHora").toLocalDateTime());
            evento.setVagas(rs.getInt("vagas"));
            lista.add(evento);
        }
            return lista;
    }
    @Override
    public Atracao alteraSenha(int id, String senha) throws Exception {
        Connection c = ConnectionFactory.getConnection();

        String sql= "UPDATE atracao\n " +
                "SET\n " +
                "`senha` = md5(?) " +
                "WHERE `idAtracao` = ?;";

        PreparedStatement pst = c.prepareStatement(sql);
        pst.setString(1, senha);
        pst.setInt(2, id);

        pst.execute();

        return buscarPelaChave(id);
    }
}


