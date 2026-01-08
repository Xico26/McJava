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
import java.util.Objects;
import java.util.Scanner;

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

        // menuUI.setPreCondition(1, ()->this.sistemaRestaurantes.existemRestaurantes());
        // menuUI.setPreCondition(2, ()->this.sistemaRestaurantes.existemRestaurantes());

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
        String funcionarioId = null;
        int numTentativas = 0;

        while (funcionarioId == null && numTentativas < 3) {
            System.out.print("Introduza o seu username: ");
            String username = scanner.next();
            System.out.print("Introduza a sua password: ");
            String password = scanner.next();

            funcionarioId = this.sistemaRestaurantes.validaAcesso(username, password);

            if (funcionarioId == null) {
                System.out.println("Credenciais inválidas!");
                numTentativas++;
            }
        }

        if (funcionarioId == null) {
            System.out.println("Número máximo de tentativas atingidas!");
            return;
        }

        String restauranteId = this.sistemaRestaurantes.getRestauranteFuncionario(funcionarioId);
        if (restauranteId == null) {
            System.out.println("Sem restaurante associado!");
            return;
        }

        String postoTrabalhoId = this.sistemaRestaurantes.getPostoTrabalhoFuncionario(restauranteId, funcionarioId);
        if (postoTrabalhoId == null) {
            System.out.println("Sem posto de trabalho associado!");
            return;
        }

        DisplayFuncionario df = new DisplayFuncionario(sistemaRestaurantes, restauranteId, funcionarioId, postoTrabalhoId);

        df.run();
    }

    private void modoGestor() {
        String funcionarioId = null;
        int numTentativas = 0;

        while (funcionarioId == null && numTentativas < 3) {
            System.out.print("Introduza o seu username: ");
            String username = scanner.nextLine();
            System.out.print("Introduza a sua password: ");
            String password = scanner.nextLine();

            funcionarioId = this.sistemaRestaurantes.validaAcesso(username, password);

            if (funcionarioId == null) {
                System.out.println("Credenciais inválidas!");
                numTentativas++;
            }
        }

        if (funcionarioId == null) {
            System.out.println("Número máximo de tentativas atingidas!");
            return;
        }

        String cargo = this.sistemaRestaurantes.getCargo(funcionarioId);

        if (!(Objects.equals(cargo, "ADMINISTRADOR") || Objects.equals(cargo, "GESTOR_RESTAURANTE"))) {
            System.out.println("Sem permissões!");
            return;
        }

        GestaoUI gestaoUI = new GestaoUI(sistemaRestaurantes, funcionarioId, cargo);

        gestaoUI.run();
    }
}
