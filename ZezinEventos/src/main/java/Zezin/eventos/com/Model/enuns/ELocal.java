package Zezin.eventos.com.Model.enuns;

import java.time.LocalDateTime;

public enum ELocal {
    PALCOM(3000, 10000), PRACACITICA(2500, 7500), PEC(1200, 6000), TEATROCENTRAL(1750, 12000), CULTUAL(2000,8000), MUSIKA(500, 4000), TERRACO(6000, 15000), DANCE(800, 1600);


    private int capacidade;
    private double precoLocacaoPorHora;

    ELocal(int capacidade, double precoLocacaoPorHora) {
        this.capacidade = capacidade;
        this.precoLocacaoPorHora = precoLocacaoPorHora;
    }
    public void setConfirma(int lugares){
        capacidade -= lugares;
    }
    public int getCapacidade(){
        return capacidade;
    }
    public double getPrecoLocacaoPorHora(){
        return precoLocacaoPorHora;
    }
}
