package Zezin.eventos.com.DAO;

import java.util.ArrayList;

public interface IGenericsDAO <C, K> {
    public void inserir(C obj) throws Exception;
    public void apagar(K id)throws Exception;
    public void alterar(C obj)throws Exception;
    public ArrayList<C> buscarTodos() throws Exception;
    public C buscarPelaChave(K id) throws Exception;
}
