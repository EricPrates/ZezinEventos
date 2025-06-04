package Zezin.eventos.com.DAO;

public interface IUserDAO <C>{
    public C buscarPeloLoginSenha();
    public C alterarSenha();
}
