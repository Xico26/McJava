package io.github.xico26.sistemarestaurantes.restaurante;

public class EstatisticasRestaurante {
    private final int totalPedidos;
    private final double faturacao;
    private final double tempoMedioEspera;

    public EstatisticasRestaurante(int totalPedidos, double faturacao, double tempoMedioEspera) {
        this.totalPedidos = totalPedidos;
        this.faturacao = faturacao;
        this.tempoMedioEspera = tempoMedioEspera;
    }

    public int getTotalPedidos() {
        return totalPedidos;
    }

    public double getFaturacao() {
        return faturacao;
    }

    public double getTempoMedioEspera() {
        return tempoMedioEspera;
    }
}
