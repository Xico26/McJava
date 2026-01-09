package io.github.xico26.ui;

import io.github.xico26.sistemarestaurantes.ISistemaRestaurantes;
import io.github.xico26.sistemarestaurantes.ingredientes.Alergenio;
import io.github.xico26.sistemarestaurantes.pedidos.MetodoPagamento;
import io.github.xico26.sistemarestaurantes.pedidos.Pedido;
import io.github.xico26.sistemarestaurantes.pedidos.TipoEntrega;
import io.github.xico26.sistemarestaurantes.produtos.Produto;
import io.github.xico26.sistemarestaurantes.produtos.Menu;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Kiosk {
    private final ISistemaRestaurantes sistemaRestaurantes;
    private final Scanner scanner;
    private final String restauranteId;
    private Pedido pedidoAtual;
    private List<Produto> produtos;
    private List<Menu> menus;
    private List<Alergenio> alergeniosExcluidos;

    public Kiosk(ISistemaRestaurantes sistemaRestaurantes, String restauranteId) {
        this.sistemaRestaurantes = sistemaRestaurantes;
        this.scanner = new Scanner(System.in);
        this.restauranteId = restauranteId;
        this.pedidoAtual = null;
        this.produtos = null;
        this.menus = null;
        this.alergeniosExcluidos = new ArrayList<>();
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
        MenuUI menu = new MenuUI("Selecione uma opção", new String[]{
                "Começar pedido com Menu",
                "Construir pedido Item a Item",
                "Visualizar pedido",
                "Editar pedido",
                "Finalizar pedido",
        });

        menu.setPreCondition(1, () -> this.pedidoAtual == null && this.sistemaRestaurantes.existemMenus(restauranteId));
        menu.setPreCondition(2, () -> this.pedidoAtual == null && this.sistemaRestaurantes.existemProdutos(restauranteId));
        menu.setPreCondition(3, () -> this.pedidoAtual != null);
        menu.setPreCondition(4, () -> this.pedidoAtual != null);
        menu.setPreCondition(5, () -> this.pedidoAtual != null);

        menu.setHandler(1, () -> {
            this.pedidoAtual = new Pedido();
            this.pedidoAtual.setRestauranteId(restauranteId);
            selecionarMenu();
        });
        menu.setHandler(2, () -> {
            this.pedidoAtual = new Pedido();
            this.pedidoAtual.setRestauranteId(restauranteId);
            selecionarItem();
        });
        menu.setHandler(3, this::visualizarPedido);
        menu.setHandler(4, this::selecionarItem);
        menu.setHandler(5, this::menuFinalizarPedidoInicial);

        menu.run();
    }

    private void filtrarAlergenios() {
        List<Alergenio> alergenios = this.sistemaRestaurantes.getAlergenios();
        String[] nomesAlergenios = alergenios.stream().map(Alergenio::getNome).toArray(String[]::new);

        MenuUI menu = new MenuUI("Selecione os alergénios a filtrar:", nomesAlergenios);

        for (int i = 0; i < alergenios.size(); i++) {
            int index = i;
            menu.setHandler(index + 1, () -> {
                this.alergeniosExcluidos.add(alergenios.get(index));
                System.out.println("Adicionado à lista de alergénios a filtrar.");
            });
        }

        menu.run();
    }

    private void selecionarMenu() {
        if (this.menus == null) {
            this.menus = this.sistemaRestaurantes.getMenus(restauranteId);
        }

        if (this.alergeniosExcluidos.isEmpty()) {
            System.out.print("Deseja filtrar alergénios (Sim/Não): ");
            String in = scanner.next();
            if (in.equals("Sim")) {
                this.filtrarAlergenios();
            }
        }

        List<Menu> menusFiltrados = new ArrayList<>();

        if (!this.alergeniosExcluidos.isEmpty()) {
            for (Menu menu : this.menus) {
                if (!menu.contemAlergeniosExcluidos(this.alergeniosExcluidos)) {
                    menusFiltrados.add(menu);
                }
            }
        }

        if (menusFiltrados.isEmpty()) {
            System.out.println("Sem menus disponíveis!");
            return;
        }

        String[] nomesMenus = menusFiltrados.stream().map(Menu::getNome).toArray(String[]::new);
        MenuUI menuMenus = new MenuUI("Menus disponíveis",nomesMenus);
        for (int i = 0; i < menusFiltrados.size(); i++) {
            int index = i;
            menuMenus.setHandler(index+1,() -> {
                if (!this.pedidoAtual.getProdutos().contains(menusFiltrados.get(index))) {
                    this.pedidoAtual.adicionarProduto(menusFiltrados.get(index));
                    System.out.println("Menu adicionado com sucesso! Lista de produtos atualizada:");
                    for (Produto produto : this.pedidoAtual.getProdutos()) {
                        System.out.println(produto);
                    }
                } else {
                    System.out.println("Menu já adicionado!");
                }
            });
        }

        menuMenus.run();
    }

    private void selecionarItem() {
        if (this.produtos == null) {
            this.produtos =  this.sistemaRestaurantes.getProdutosIndividuais(restauranteId);
        }

        if (this.alergeniosExcluidos.isEmpty()) {
            System.out.print("Deseja filtrar alergénios (Sim/Não): ");
            String in = scanner.next();
            if (in.equals("Sim")) {
                this.filtrarAlergenios();
            }
        }

        List<Produto> produtosFiltrados = new ArrayList<>();

        if (!this.alergeniosExcluidos.isEmpty()) {
            for (Produto produto : this.produtos) {
                if (!produto.contemAlergeniosExcluidos(this.alergeniosExcluidos)) {
                    produtosFiltrados.add(produto);
                }
            }
        } else {
            produtosFiltrados.addAll(produtos);
        }

        if (produtosFiltrados.isEmpty()) {
            System.out.println("Sem produtos disponíveis!");
            return;
        }

        String[] nomesProdutos = produtosFiltrados.stream().map(Produto::getNome).toArray(String[]::new);
        MenuUI menuProdutos = new MenuUI("Produtos disponíveis", nomesProdutos);
        for (int i = 0; i < produtosFiltrados.size(); i++) {
            int index = i;
            menuProdutos.setHandler(index+1,() -> {
                if (!this.pedidoAtual.getProdutos().contains(produtosFiltrados.get(index))) {
                    this.pedidoAtual.adicionarProduto(produtosFiltrados.get(index));
                    System.out.println("Produto adicionado com sucesso! Lista de produtos atualizada:");
                    for (Produto produto : this.pedidoAtual.getProdutos()) {
                        System.out.println(produto);
                    }
                } else {
                    System.out.println("Produto já adicionado!");
                }
            });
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

    private void menuFinalizarPedidoInicial() {
        System.out.println("FINALIZAR PEDIDO");

        MenuUI menuNotas = new MenuUI ("Deseja adicionar notas ao seu pedido?", new String[]{
                "Sim",
                "Não"
        });

        menuNotas.setHandler(1, () -> {
            System.out.println("Introduza a nota a adicionar:");
            String nota = scanner.nextLine();
            this.pedidoAtual.setNotasPedido(nota);
            menuPagamento();
        });
        menuNotas.setHandler(2, this::menuPagamento);

        menuNotas.runOnce();
    }

    private void menuPagamento() {
        System.out.println("TOTAL A PAGAR: " + this.pedidoAtual.getPreco() + "€");
        MenuUI menuPagamento = new MenuUI("Selecione um método de pagamento", new String[]{
                "Dinheiro",
                "Cartão Multibanco",
                "MBWay"
        });

        menuPagamento.setHandler(1, () -> {
            this.pedidoAtual.setMetodoPagamento(MetodoPagamento.DINHEIRO);
            menuSelecionarEntrega();
        });
        menuPagamento.setHandler(2, () -> {
            this.pedidoAtual.setMetodoPagamento(MetodoPagamento.CARTAO);
            menuSelecionarEntrega();
        });
        menuPagamento.setHandler(3, () -> {
            this.pedidoAtual.setMetodoPagamento(MetodoPagamento.MBWAY);
            menuSelecionarEntrega();
        });

        menuPagamento.runOnce();
    }

    private void menuSelecionarEntrega() {
        System.out.println("TOTAL A PAGAR: " + this.pedidoAtual.getPreco() + "€");
        MenuUI menuEntrega = new MenuUI("Selecione uma opção", new String[]{
                "Comer no restaurante",
                "Levar para casa",
        });

        menuEntrega.setHandler(1, () -> {
            this.pedidoAtual.setTipoEntrega(TipoEntrega.LOCAL);
            finalizarPedidoUI();
        });
        menuEntrega.setHandler(2, () -> {
            this.pedidoAtual.setTipoEntrega(TipoEntrega.TAKE_AWAY);
            finalizarPedidoUI();
        });

        menuEntrega.runOnce();
    }

    private void finalizarPedidoUI () {
        String nif = null;
        scanner.nextLine();
        while (nif == null) {
            System.out.println("Introduza o seu NIF:");
            nif = scanner.nextLine();

            if (nif.length() != 9) {
                nif = null;
            }
        }

        this.pedidoAtual.setNifCliente(nif);

        System.out.println("Obrigado pelo seu pedido!");
        visualizarPedido();

        System.out.println(this.pedidoAtual);

        this.sistemaRestaurantes.finalizarPedido(this.pedidoAtual, this.restauranteId);
    }

}
