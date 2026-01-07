package io.github.xico26.ui;

import io.github.xico26.sistemarestaurantes.ISistemaRestaurantes;

import java.util.Scanner;

public class GestaoUI {
    private ISistemaRestaurantes sistemaRestaurantes;
    private Scanner scanner;
    private String managerId;
    private String restauranteSelecionadoId;

    public GestaoUI(ISistemaRestaurantes sistemaRestaurantes, String managerId) {
        this.sistemaRestaurantes = sistemaRestaurantes;
        this.scanner = new Scanner(System.in);
        this.managerId = managerId;
        this.restauranteSelecionadoId = null;
    }
}
