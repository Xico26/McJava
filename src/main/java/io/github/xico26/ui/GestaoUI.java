package io.github.xico26.ui;

import io.github.xico26.sistemarestaurantes.ISistemaRestaurantes;
import io.github.xico26.sistemarestaurantes.ingredientes.Alergenio;
import io.github.xico26.sistemarestaurantes.ingredientes.Ingrediente;
import io.github.xico26.sistemarestaurantes.produtos.Menu;
import io.github.xico26.sistemarestaurantes.restaurante.Restaurante;

import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class GestaoUI {
    private ISistemaRestaurantes sistemaRestaurantes;
    private Scanner scanner;
    private String managerId;
    private String restauranteSelecionadoId;
    public String cargoFuncionario;

    public GestaoUI(ISistemaRestaurantes sistemaRestaurantes, String managerId, String cargo) {
        this.sistemaRestaurantes = sistemaRestaurantes;
        this.scanner = new Scanner(System.in);
        this.managerId = managerId;
        this.restauranteSelecionadoId = null;
        this.cargoFuncionario = cargo;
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

        menu.setPreCondition(2, () -> Objects.equals(this.cargoFuncionario, "ADMINISTRADOR"));
        menu.setPreCondition(3, () -> Objects.equals(this.cargoFuncionario, "ADMINISTRADOR"));
        menu.setPreCondition(4, () -> Objects.equals(this.cargoFuncionario, "ADMINISTRADOR"));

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

        menu.run();
    }

    private void verRestaurantes() {
        List<Restaurante> restaurantes = this.sistemaRestaurantes.getRestaurantes();

        if (restaurantes.isEmpty()) {
            System.out.println("Nenhum Restaurante encontrado!");
            return;
        }

        String[] nomesRestaurantes = restaurantes.stream().map(Restaurante::getLocalizacao).toArray(String[]::new);
        MenuUI menu = new MenuUI("Ver Restaurantes", nomesRestaurantes);

        for (int i = 0; i < nomesRestaurantes.length; i++) {
            int index = i;
            menu.setHandler(index + 1, () -> gerirRestaurante(restaurantes.get(index)));
        }

        menu.run();
    }

    private void gerirRestaurante(Restaurante restaurante) {
        MenuUI menu = new MenuUI("Gerir Restaurante", new String[] {
                "Ver estatísticas",
                "Adicionar Funcionário",
                "Remover Restaurante",
        });

        menu.setHandler(1, () -> verEstatisticasRestaurante(restaurante.getId()));
        menu.setHandler(2, () -> adicionarFuncionario(restaurante.getId()));
        menu.setHandler(3, () -> removerRestaurante(restaurante.getId()));

        menu.run();
    }

    private void removerRestaurante(String id) {
    }

    private void adicionarFuncionario(String id) {
    }

    private void verEstatisticasRestaurante(String id) {
    }

    private void adicionarRestaurante() {
        System.out.println("ADICIONAR RESTAURANTE");
        System.out.print("Introduza a localização do Restaurante: ");
        String localizacao = scanner.nextLine();

        this.sistemaRestaurantes.adicionaRestaurante(localizacao);
    }

    private void gerirProdutos() {
        MenuUI menu = new MenuUI("Gestão de Produtos", new String[] {
                "Ver Produtos",
                "Adicionar Produto",
        });

        menu.setHandler(1, this::verProdutos);
        menu.setHandler(2, this::adicionarProduto);

        menu.run();
    }

    private void gerirIngredientes() {
        MenuUI menu = new MenuUI("Gestão de Ingredientes", new String[] {
                "Ver Ingredientes",
                "Ver Alergénios",
                "Adicionar Ingrediente",
                "Adicionar Alergénio",
        });

        menu.setHandler(1, this::verIngredientes);
        menu.setHandler(2, this::verAlergenios);
        menu.setHandler(3, this::adicionarIngrediente);
        menu.setHandler(4, this::adicionarAlergenio);

        menu.run();
    }

    private void verIngredientes() {
        List<Ingrediente> ingredientes = this.sistemaRestaurantes.getIngredientes();

        if (ingredientes.isEmpty()) {
            System.out.println("Nenhum Ingrediente encontrado!");
            return;
        }

        int i = 1;
        for (Ingrediente ingrediente : ingredientes) {
            System.out.println(i + ". " + ingrediente.getNome());
            i++;
        }
    }

    private void verAlergenios() {
        List<Alergenio> alergenios = this.sistemaRestaurantes.getAlergenios();

        if (alergenios.isEmpty()) {
            System.out.println("Nenhum Alergénio encontrado!");
            return;
        }

        int i = 1;
        for (Alergenio alergenio : alergenios) {
            System.out.println(i + ". " + alergenio.getNome());
            i++;
        }
    }

    private void adicionarIngrediente() {
        System.out.println("ADICIONAR INGREDIENTE");
        System.out.print("Introduza o nome do ingrediente: ");
        String nome = scanner.nextLine();

        this.sistemaRestaurantes.adicionaIngrediente(nome);
    }

    private void adicionarAlergenio() {
        System.out.println("ADICIONAR INGREDIENTE");
        System.out.print("Introduza o nome do alergénio: ");
        String nome = scanner.nextLine();

        this.sistemaRestaurantes.adicionaAlergenio(nome);
    }
}
