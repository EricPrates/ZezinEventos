package Zezin.eventos.com.Model.Usuario;

import Zezin.eventos.com.Model.ZezinEventos.Evento;
import Zezin.eventos.com.Model.enuns.ETipoAtracao;

import java.util.ArrayList;

public class Atracao extends Usuario{
    private ETipoAtracao tipoAtracao;
    private double preco;
    private Evento evento;


    public Atracao(int id, String nome, ArrayList<Evento> eventos, String login, String senha, ETipoAtracao tipoAtracao, double preco) {
        super(id, nome, eventos, login, senha);
        this.tipoAtracao = tipoAtracao;
        this.preco = preco;
    }

    public Atracao(){

    }

    public ETipoAtracao getAtracao() {
        return tipoAtracao;
    }

    public void setETipoAtracao(ETipoAtracao tipoAtracao) {
        this.tipoAtracao = Atracao.this.tipoAtracao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
}
