package io.github.xico26.ui;

import io.github.xico26.sistemarestaurantes.ISistemaRestaurantes;
import io.github.xico26.sistemarestaurantes.produtos.Menu;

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

    public void run() {
        System.out.println("--------------------");
        System.out.println("MODO DE ADMINISTRAÇÃO");
        System.out.println("--------------------");
        System.out.println("Bem vindo ao McJava!");
        this.menuPrincipal();
        System.out.println("A sair...");
    }

    private void menuPrincipal() {
        MenuUI menu = new MenuUI("Selecione uma opção", new String[] {
                "Consultar Estatísticas",
                "Gerir Restaurantes",
                "Gerir Produtos",
                "Gerir Ingredientes",
        });

        menu.setHandler(1, this::consultarEstatisticas);
        menu.setHandler(2, this::gerirRestaurantes);
        menu.setHandler(3, this::gerirProdutos);
        menu.setHandler(4, this::gerirIngredientes);

        menu.run();
    }

    private void consultarEstatisticas() {

    }

    private void gerirRestaurantes() {
        MenuUI menu = new MenuUI("Gestão de Restaurantes", new String[] {
                "Ver Restaurantes",
                "Adicionar Restaurante",
        });

        menu.setHandler(1, this::verRestaurantes);
        menu.setHandler(2, this::adicionarRestaurante);
    }

    private void verRestaurantes() {

    }

    private void adicionarRestaurante() {
        System.out.println("ADICIONAR RESTAURANTE");
        System.out.print("Introduza a localização do Restaurante: ");
        String localizacao = scanner.next();
        this.sistemaRestaurantes.adicionaRestaurante(localizacao);
    }

    private void gerirProdutos() {

    }

    private void gerirIngredientes() {

    }
}
