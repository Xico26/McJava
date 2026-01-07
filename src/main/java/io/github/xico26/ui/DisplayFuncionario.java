package io.github.xico26.ui;

import io.github.xico26.sistemarestaurantes.ISistemaRestaurantes;
import io.github.xico26.sistemarestaurantes.restaurante.Restaurante;

import java.util.Scanner;

public class DisplayFuncionario {
    private ISistemaRestaurantes sistemaRestaurantes;
    private Scanner scanner;
    private String restauranteId;
    private String funcionarioId;
    private String postoTrabalhoId;

    public DisplayFuncionario (ISistemaRestaurantes sistemaRestaurantes, String restauranteId, String funcionarioId, String postoTrabalhoId) {
        this.sistemaRestaurantes = sistemaRestaurantes;
        this.scanner = new Scanner(System.in);
        this.restauranteId = restauranteId;
        this.funcionarioId = funcionarioId;
        this.postoTrabalhoId = postoTrabalhoId;
    }
}
