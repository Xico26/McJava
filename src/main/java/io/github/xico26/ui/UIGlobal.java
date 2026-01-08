/*
 *  DISCLAIMER: Este código foi criado para discussão e edição durante as aulas práticas de DSS, representando
 *  uma solução em construção. Como tal, não deverá ser visto como uma solução canónica, ou mesmo acabada.
 *  É disponibilizado para auxiliar o processo de estudo. Os alunos são encorajados a testar adequadamente o
 *  código fornecido e a procurar soluções alternativas, à medida que forem adquirindo mais conhecimentos.
 */
package io.github.xico26.ui;

import io.github.xico26.sistemarestaurantes.ISistemaRestaurantes;
import io.github.xico26.sistemarestaurantes.SistemaRestaurantesFacade;
import io.github.xico26.sistemarestaurantes.produtos.Produto;
import io.github.xico26.sistemarestaurantes.restaurante.Restaurante;

import java.util.List;
import java.util.Scanner;

/**
 * Exemplo de interface em modo texto.
 *
 * @author DSS
 * @version 20230915
 */
public class UIGlobal {
    private ISistemaRestaurantes sistemaRestaurantes;
    private Scanner scanner;

    /**
     * Construtor.
     *
     * Cria os menus e a camada de negócio.
     */
    public UIGlobal() {
        this.sistemaRestaurantes = new SistemaRestaurantesFacade();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Executa o menu principal e invoca o método correspondente à opção seleccionada.
     */
    public void run() {
        System.out.println("--------------------");
        System.out.println("SISTEMA DE GESTÃO DE RESTAURANTES");
        System.out.println("--------------------");
        this.menuPrincipal();
        System.out.println("A sair...");
    }

    /**
     * MenuUI Principal
     */
    private void menuPrincipal() {
        MenuUI menuUI = new MenuUI("Selecione o modo de utilização", new String[]{
                "Modo Kiosk",
                "Modo Posto de Trabalho",
                "Modo Gestor"
        });

        // Registar pré-condições das transições
        // menuUI.setPreCondition(1, ()->this.sistemaRestaurantes.existemRestaurantes());
        // menuUI.setPreCondition(2, ()->this.sistemaRestaurantes.existemRestaurantes());

        // Registar os handlers das transições
        menuUI.setHandler(1, this::modoKiosk);
        menuUI.setHandler(2, this::modoPostoTrabalho);
        menuUI.setHandler(3, this::modoGestor);

        menuUI.run();
    }

    private void modoKiosk() {
        List<Restaurante> restaurantes = this.sistemaRestaurantes.getRestaurantes();

        if (restaurantes.isEmpty()) {
            System.out.println("Sem restaurantes disponíveis!");
            return;
        }

        String[] nomesRestaurantes = restaurantes.stream().map(Restaurante::getLocalizacao).toArray(String[]::new);
        MenuUI menuRestaurantes = new MenuUI("Escolha um restaurante:", nomesRestaurantes);
        for (int i = 0; i < restaurantes.size(); i++) {
            int index = i;
            menuRestaurantes.setHandler(index+1, () -> {
                Kiosk kiosk = new Kiosk (this.sistemaRestaurantes, restaurantes.get(index + 1).getId());
                kiosk.run();
            });
        }

        menuRestaurantes.run();
    }

    private void modoPostoTrabalho() {
        System.out.println("not implemented");
    }

    private void modoGestor() {
        System.out.println("Modo Gestor");
    }
}
