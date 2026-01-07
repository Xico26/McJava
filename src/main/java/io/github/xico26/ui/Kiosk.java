package io.github.xico26.ui;

import io.github.xico26.sistemarestaurantes.ISistemaRestaurantes;

import java.util.Scanner;

public class Kiosk {
    private ISistemaRestaurantes sistemaRestaurantes;
    private Scanner scanner;
    private String restauranteId;
    private String pedidoAtualId;
    private String clienteAtualId;

    public Kiosk(ISistemaRestaurantes sistemaRestaurantes, String restauranteId) {
        this.sistemaRestaurantes = sistemaRestaurantes;
        this.scanner = new Scanner(System.in);
        this.restauranteId = restauranteId;
        this.pedidoAtualId = null;
        this.clienteAtualId = null;
    }



}
