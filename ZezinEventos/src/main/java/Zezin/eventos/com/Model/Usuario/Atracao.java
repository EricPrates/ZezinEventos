package Zezin.eventos.com.Model.Usuario;

import Zezin.eventos.com.Model.ZezinEventos.Evento;
import Zezin.eventos.com.Model.enuns.ETipoAtracao;

import java.util.ArrayList;

public class Atracao extends Usuario{
    private ETipoAtracao atracao;
    private double preco;
    public Atracao(ETipoAtracao atracao) {
        this.atracao = atracao;
    }

    public Atracao(int id, String nome, ArrayList<Evento> eventos, String login, String senha, ETipoAtracao atracao, double preco) {
        super(id, nome, eventos, login, senha);
        this.atracao = atracao;
        this.preco = preco;
    }

    public Atracao(){

    }

    public ETipoAtracao getAtracao() {
        return atracao;
    }

    public void setAtracao(ETipoAtracao atracao) {
        this.atracao = atracao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
}
