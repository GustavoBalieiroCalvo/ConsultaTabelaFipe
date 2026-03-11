package com.tabelafipe.buscafipe.main.model;

public class Veiculo {
    private String marca;
    private String modelo;
    private String valor;
    private int anoModelo;
    private String combustivel;
    private String codigoFipe;
    private char siglaCombustivel;


    public Veiculo(VeiculoTransicao veiculoTransicao){
        this.marca = veiculoTransicao.marca();
        this.modelo = veiculoTransicao.modelo();
        this.valor = veiculoTransicao.valor();
        this.anoModelo = veiculoTransicao.anoModelo();
        this.combustivel = veiculoTransicao.combustivel();
        this.codigoFipe = veiculoTransicao.codigoFipe();
        this.siglaCombustivel = veiculoTransicao.siglaCombustivel();
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getValor() {
        return valor;
    }

    public int getAnoModelo() {
        return anoModelo;
    }

    public String getCombustivel() {
        return combustivel;
    }

    public String getCodigoFipe() {
        return codigoFipe;
    }

    public char getSiglaCombustivel() {
        return siglaCombustivel;
    }

    @Override
    public String toString() {
        return "Veiculo{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", valor='" + valor + '\'' +
                ", anoModelo=" + anoModelo +
                ", combustivel='" + combustivel + '\'' +
                ", codigoFipe='" + codigoFipe + '\'' +
                ", siglaCombustivel=" + siglaCombustivel +
                '}';
    }
}
