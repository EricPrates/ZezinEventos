package Zezin.eventos.com.DAO;

import Zezin.eventos.com.DAO.conexao.ConnectionFactory;
import Zezin.eventos.com.Model.Usuario.Administrador;
import Zezin.eventos.com.Model.Usuario.Atracao;
import Zezin.eventos.com.Model.Usuario.Participante;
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

public class EventoDAO implements IGenericsDAO<Evento, Integer> {
    @Override
    public void inserir(Evento obj) throws Exception {
        if (obj.getNome().isEmpty()) {
            throw new Exception("O nome do Evento não pode ser nulo");
        }
        Connection c = ConnectionFactory.getConnection();

        String sql = "INSERT INTO `zezineventos`.`evento`\n" +
                "(`idEvento`,\n" +
                "`tipoEvento`,\n" +
                "`nome`,\n" +
                "`ELocal`,\n" +
                "`dataHora`,\n" +
                "`vagas`,\n" +
                "`idAdministrador`)\n" +
                "VALUES\n" +
                "(?,?,?,?,?,?,?);";

        PreparedStatement pst = c.prepareStatement(sql);
         pst.setInt(1, obj.getId());             
        pst.setString(2, obj.getTipo().toString());
        pst.setString(3, obj.getNome());
        pst.setString(4, obj.getLocal().toString());
        pst.setObject(5, obj.getDataHora().toString());
        pst.setInt(6, obj.getVagas());
        pst.setInt(7, obj.getAdm().getId());
        pst.execute();

        String sqlAtracaoEvento = "INSERT INTO evento_atracao (idEvento, idAtracao) VALUES (?, ?)";
        ;

        PreparedStatement pstEA = c.prepareStatement(sqlAtracaoEvento);

        for (Atracao atr : obj.getAtracoes()) {
            pstEA.setInt(1, obj.getId());
            pstEA.setInt(2, atr.getId());
            pstEA.executeUpdate();

        }
        String sqlParticipanteEvento = "INSERT INTO evento_participante (idEvento, idParticipante) VALUES (?, ?)";
        ;

        PreparedStatement pstEP = c.prepareStatement(sqlParticipanteEvento);

        for (Participante participante : obj.getParticipantes()) {
            pstEP.setInt(1, obj.getId());
            pstEP.setInt(2, participante.getId());
            pstEP.executeUpdate();

        }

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
                "WHERE idEvento = ? \n";

        PreparedStatement pst = c.prepareStatement(sql);
        pst.setInt(1,id);
        pst.executeUpdate();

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
                "WHERE `idEvento` = ?";

        PreparedStatement pst = c.prepareStatement(sql);

        pst.setString(1,obj.getTipo().toString());
        pst.setString(2,obj.getNome());
        pst.setString(3, obj.getLocal().toString());
        pst.setObject(4, obj.getDataHora());
        pst.setInt(5, obj.getVagas());
        pst.setInt(6, obj.getAdm().getId());
        pst.setInt(7,obj.getId());
        pst.execute();

        String sqlDelAtracaoEvento = "delete from evento_atracao where idEvento = ?";
        ;

        PreparedStatement pstDEA = c.prepareStatement(sqlDelAtracaoEvento);
        pstDEA.setInt(1, obj.getId());
        pstDEA.executeUpdate();


        String sqlIserirAtracao = "INSERT INTO evento_atracao (idEvento, idAtracao) VALUES (?, ?)";
        PreparedStatement pstIA = c.prepareStatement(sqlIserirAtracao);

        for(Atracao atracao: obj.getAtracoes()){
            pstIA.setInt(1,obj.getId());
            pstIA.setInt(2, atracao.getId());
            pstIA.executeUpdate();
        }

        String sqlDelParticipanteEvento = "DELETE from evento_participante where idEvento = ?";
        ;

        PreparedStatement pstDEP = c.prepareStatement(sqlDelParticipanteEvento);
        pstDEP.setInt(1, obj.getId());
        pstDEP.executeUpdate();

        String sqlInserirParticipante = "INSERT INTO evento_participante (idEvento, idParticipante) VALUES (?, ?)";
        PreparedStatement pstIP = c.prepareStatement(sqlInserirParticipante);

        for(Participante participante: obj.getParticipantes()){
            pstIP.setInt(1,obj.getId());
            pstIP.setInt(2, participante.getId());
            pstIP.executeUpdate();
        }


    }

    @Override
    public ArrayList<Evento> buscarTodos() throws Exception {

        Connection c = ConnectionFactory.getConnection();

        String sql = "select e.idEvento,e.tipoEvento, e.nome as enome, e.ELocal, e.dataHora, e.vagas, e.idAdministrador as eidAdministrador,\n" +
                "a.idAdministrador as aidAdministrador, a.nome as anome, a.login as alogin, a.senha as asenha, a.idEvento as aidEvento a.administrador as aidAdministrador\n" +
                "from evento e inner join administrador a on \n" +
                "evento.idAdministrador = administrador.idAdministrador";


        PreparedStatement pst = c.prepareStatement(sql);

        ResultSet rs = pst.executeQuery();

        ArrayList <Evento> lista = new ArrayList<>();
        while (rs.next()){
            Evento evento = new Evento();
            evento.setTipo(EtipoEvento.valueOf(rs.getString("tipoEvento")));
            evento.setNome(rs.getString("enome"));
            evento.setLocal(ELocal.valueOf(rs.getString("ELocal")));
            evento.setDataHora(rs.getTimestamp("dataHora").toLocalDateTime());
            evento.setVagas(rs.getInt("vagas"));

            Administrador adm = new Administrador();
            adm.setId(rs.getInt("aidAdministrador"));
            adm.setLogin(rs.getString("alogin"));
            adm.setSenha(rs.getString("asenha"));
            adm.setNome(rs.getString("anome"));

            evento.setParticipantes(carregarParticipantes(evento.getId()));
            evento.setAtracoes(carregarAtracoes(evento.getId()));
            evento.setAdm(adm);
            lista.add(evento);
        }
        return lista;
    }

    @Override
    public Evento buscarPelaChave(Integer id) throws Exception {
        if(!verificaValidadeId(id)) {
            throw new Exception("Informe um id válido");
        }
            Connection c = ConnectionFactory.getConnection();

            String sql = "select e.idEvento,e.tipoEvento, e.nome as enome, e.ELocal, e.dataHora, e.vagas, e.idAdministrador as eidAdministrador,\n" +
                    "a.idAdministrador as aidAdministrador, a.nome as anome, a.login as alogin, a.senha as asenha, a.idEvento as aidEvento, a.administrador as aidAdministrador\n" +
                    "from evento e inner join administrador a on \n" +
                    "where e.idEvento = ?";

            PreparedStatement pst = c.prepareStatement(sql);
            pst.setInt(1,id);

            ResultSet rs = pst.executeQuery();
             Evento evento = null;
            if(rs.next()){
                evento = new Evento();
                evento.setNome(rs.getString("enome"));
                evento.setId(rs.getInt("eidEvento"));
                evento.setTipo(EtipoEvento.valueOf(rs.getString("etipoEvento")));
                evento.setLocal(ELocal.valueOf(rs.getString("eELocal")));
                evento.setDataHora(rs.getTimestamp("edataHora").toLocalDateTime());

                Administrador adm = new Administrador();

                adm.setId(rs.getInt("aidAdministrador"));
                adm.setLogin(rs.getString("alogin"));
                adm.setSenha(rs.getString("asenha"));
                adm.setNome(rs.getString("anome"));

                evento.setAdm(adm);

                evento.setAtracoes(carregarAtracoes(id));
                evento.setParticipantes(carregarParticipantes(id));
            }
        return evento;
    }
    public ArrayList <Participante> carregarParticipantes(int id) throws SQLException, ClassNotFoundException {

        Connection c = ConnectionFactory.getConnection();

        String sql = "SELECT p.idParticipante as pidParticipante, p.nome, p.login,p.senha FROM participante p \n" +
                "     INNER JOIN evento_participante ep ON p.idParticipante = ep.idParticipante \n" +
                "     WHERE ep.idEvento = ?";

        PreparedStatement pst = c.prepareStatement(sql);

        pst.setInt(1,id);

        ResultSet rs = pst.executeQuery();
        ArrayList <Participante> lista = new ArrayList<>();
        while (rs.next()){
            Participante participante = new Participante();
            participante.setId(rs.getInt("pidParticipante"));
            participante.setNome(rs.getString("nome"));
            participante.setLogin(rs.getString("login"));
            participante.setSenha(rs.getString("senha"));
            lista.add(participante);
        }
        return lista;
    }
    public ArrayList <Atracao> carregarAtracoes(int id) throws SQLException, ClassNotFoundException {

        Connection c = ConnectionFactory.getConnection();

        String sql = "SELECT a.nome, a.idAtracao,a.login, a.senha, a.ETipoAtracao, a.preco  FROM atracao a \n" +
                "     INNER JOIN evento_atracao ea ON a.idAtracao = ea.idAtracao \n" +
                "     WHERE ea.idEvento = ?";

        PreparedStatement pst = c.prepareStatement(sql);

        pst.setInt(1,id);

        ResultSet rs = pst.executeQuery();
        ArrayList <Atracao> lista = new ArrayList<>();
        while (rs.next()){
            Atracao atracao = new Atracao();
            atracao.setId(rs.getInt("idAtracao"));
            atracao.setETipoAtracao(ETipoAtracao.valueOf(rs.getString("ETipoAtracao")));
            atracao.setPreco(rs.getDouble("preco"));
            atracao.setNome(rs.getString("nome"));
            atracao.setLogin(rs.getString("login"));
            atracao.setSenha(rs.getString("senha"));
            lista.add(atracao);
        }
        return lista;
    }
}
