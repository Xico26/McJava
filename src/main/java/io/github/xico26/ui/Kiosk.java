package io.github.xico26.ui;

import io.github.xico26.sistemarestaurantes.ISistemaRestaurantes;
import io.github.xico26.sistemarestaurantes.pedidos.MetodoPagamento;
import io.github.xico26.sistemarestaurantes.pedidos.Pedido;
import io.github.xico26.sistemarestaurantes.produtos.Produto;
import io.github.xico26.sistemarestaurantes.produtos.Menu;


import java.util.List;
import java.util.Scanner;

public class Kiosk {
    private ISistemaRestaurantes sistemaRestaurantes;
    private Scanner scanner;
    private String restauranteId;
    private Pedido pedidoAtual;

    public Kiosk(ISistemaRestaurantes sistemaRestaurantes, String restauranteId) {
        this.sistemaRestaurantes = sistemaRestaurantes;
        this.scanner = new Scanner(System.in);
        this.restauranteId = restauranteId;
        this.pedidoAtual = null;
    }

    /**
     * Executa o menu principal e invoca o método correspondente à opção seleccionada.
     */
    public void run() {
        System.out.println("--------------------");
        System.out.println("KIOSK");
        System.out.println("--------------------");
        System.out.println("Bem vindo ao McJava!");
        this.menuPrincipal();
        System.out.println("A sair...");
    }

    /**
     * MenuUI Principal
     */
    private void menuPrincipal() {
        MenuUI menu = null;

        if (this.pedidoAtual == null) {
            menu = new MenuUI("Selecione como deseja iniciar o seu pedido", new String[]{
                    "Começar com MenuUI",
                    "Construir Item a Item",
            });

            this.pedidoAtual = new Pedido();

            // Registar pré-condições das transições
            menu.setPreCondition(1, ()->this.sistemaRestaurantes.existemMenus(restauranteId));
            menu.setPreCondition(2, ()->this.sistemaRestaurantes.existemProdutos(restauranteId));

            // Registar os handlers das transições
            menu.setHandler(1, this::selecionarMenu);
            menu.setHandler(2, this::selecionarItem);
        } else {
            menu = new MenuUI("Selecione uma opção:", new String[]{
                    "Visualizar pedido",
                    "Editar pedido",
                    "Finalizar pedido",
            });

            menu.setHandler(1, this::visualizarPedido);
            menu.setHandler(2, this::selecionarItem);
            menu.setHandler(3, this::finalizarPedido);
        }


        menu.run();
    }

    private void selecionarMenu() {
        List<Menu> menus = this.sistemaRestaurantes.getMenus(restauranteId);

        if (menus.isEmpty()) {
            System.out.println("Sem menus disponíveis!");
            return;
        }

        String[] nomesMenus = menus.stream().map(Menu::getNome).toArray(String[]::new);
        MenuUI menuMenus = new MenuUI("Menus disponíveis",nomesMenus);
        for (int i = 0; i < menus.size(); i++) {
            int index = i;
            menuMenus.setHandler(index+1,() -> {
                this.pedidoAtual.adicionarProduto(menus.get(index));
            });
        }

        menuMenus.run();
    }

    private void selecionarItem() {
        List<Produto> produtos =  this.sistemaRestaurantes.getProdutosIndividuais(restauranteId);

        if (produtos.isEmpty()) {
            System.out.println("Sem produtos disponíveis!");
            return;
        }

        String[] nomesProdutos = produtos.stream().map(Produto::getNome).toArray(String[]::new);
        MenuUI menuProdutos = new MenuUI("Produtos disponíveis", nomesProdutos);
        for (int i = 0; i < produtos.size(); i++) {
            int index = i;
            menuProdutos.setHandler(index+1,() -> this.pedidoAtual.adicionarProduto(produtos.get(index)));
        }

        menuProdutos.run();
    }

    private void visualizarPedido() {
        System.out.println("PEDIDO ATUAL");
        List<Produto> produtos = this.pedidoAtual.getProdutos();

        for (Produto produto : produtos) {
            System.out.println(produto);
        }

        System.out.println("Valor total: " + this.pedidoAtual.getPreco() + "€");
    }

    private void finalizarPedido() {
        System.out.println("FINALIZAR PEDIDO");

        MenuUI menuNotas = new MenuUI ("Deseja adicionar notas ao seu pedido?", new String[]{
                "Sim",
                "Não"
        });

        menuNotas.setHandler(1, () -> {
            System.out.println("Introduza a nota a adicionar:");
            String nota = scanner.nextLine();
            this.pedidoAtual.setNotasPedido(nota);
        });

        menuNotas.run();

        System.out.println("TOTAL A PAGAR: " + this.pedidoAtual.getPreco() + "€");
        MenuUI menuPagamento = new MenuUI("Selecione um método de pagamento", new String[]{
                "Dinheiro",
                "Cartão Multibanco",
                "MBWay"
        });

        menuPagamento.setHandler(1, () -> this.pedidoAtual.setMetodoPagamento(MetodoPagamento.DINHEIRO));
        menuPagamento.setHandler(2, () -> this.pedidoAtual.setMetodoPagamento(MetodoPagamento.CARTAO));
        menuPagamento.setHandler(3, () -> this.pedidoAtual.setMetodoPagamento(MetodoPagamento.MBWAY));

        menuPagamento.run();

        String nif = null;
        while (nif == null) {
            System.out.println("Introduza o seu NIF:");
            nif = scanner.nextLine();

            if (nif.length() != 9) {
                nif = null;
            }
        }

        this.pedidoAtual.setNifCliente(nif);

        System.out.println("Obrigado pelo seu pedido!");
        System.out.println(this.pedidoAtual);

        this.sistemaRestaurantes.finalizarPedido(this.pedidoAtual, this.restauranteId);
    }

}
