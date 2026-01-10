package io.github.xico26.ui;

import io.github.xico26.sistemarestaurantes.ISistemaRestaurantes;
import io.github.xico26.sistemarestaurantes.funcionarios.CargoFuncionario;
import io.github.xico26.sistemarestaurantes.funcionarios.Funcionario;
import io.github.xico26.sistemarestaurantes.ingredientes.Alergenio;
import io.github.xico26.sistemarestaurantes.ingredientes.Ingrediente;
import io.github.xico26.sistemarestaurantes.pedidos.Pedido;
import io.github.xico26.sistemarestaurantes.produtos.*;
import io.github.xico26.sistemarestaurantes.restaurante.EstatisticasRestaurante;
import io.github.xico26.sistemarestaurantes.restaurante.PostoTrabalho;
import io.github.xico26.sistemarestaurantes.restaurante.Restaurante;

import java.util.*;

public class GestaoUI {
    private final ISistemaRestaurantes sistemaRestaurantes;
    private final Scanner scanner;
    private final String managerId;
    public final String cargoFuncionario;

    public GestaoUI(ISistemaRestaurantes sistemaRestaurantes, String managerId, String cargo) {
        this.sistemaRestaurantes = sistemaRestaurantes;
        this.scanner = new Scanner(System.in);
        this.managerId = managerId;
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
                "Consultar Estatísticas Globais",
                "Gerir Restaurantes",
                "Gerir Produtos",
                "Gerir Ingredientes",
        });

        menu.setPreCondition(1, () -> Objects.equals(this.cargoFuncionario, "ADMINISTRADOR"));
        menu.setPreCondition(3, () -> Objects.equals(this.cargoFuncionario, "ADMINISTRADOR"));
        menu.setPreCondition(4, () -> Objects.equals(this.cargoFuncionario, "ADMINISTRADOR"));

        menu.setHandler(1, this::consultarEstatisticasGlobais);
        menu.setHandler(2, this::gerirRestaurantes);
        menu.setHandler(3, this::gerirProdutos);
        menu.setHandler(4, this::gerirIngredientes);

        menu.run();
    }

    private void consultarEstatisticasGlobais() {
        System.out.println("ESTATISTICAS GLOBAIS");
        EstatisticasRestaurante estatisticasRestaurante = this.sistemaRestaurantes.getEstatisticasGlobais();

        System.out.println("Tempo médio de espera: " + estatisticasRestaurante.getTempoMedioEspera() + " segundos");
        System.out.println("Número total de pedidos: " + estatisticasRestaurante.getTotalPedidos());
        System.out.println("Faturação: " + estatisticasRestaurante.getFaturacao() + "€");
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
            menu.setPreCondition(index + 1, () -> this.sistemaRestaurantes.isGestorRestaurante(this.managerId, restaurantes.get(index).getId()));
            menu.setHandler(index + 1, () -> gerirRestaurante(restaurantes.get(index)));
        }

        menu.run();
    }

    private void gerirRestaurante(Restaurante restaurante) {
        MenuUI menu = new MenuUI("Gerir Restaurante", new String[] {
                "Ver estatísticas",
                "Adicionar Funcionário",
                "Atribuir Posto de Trabalho",
                "Ver Postos de Trabalho",
                "Ver Pedidos Atuais",
                "Gerir Stocks",
                "Enviar Comunicado ao Staff",
        });

        menu.setHandler(1, () -> verEstatisticasRestaurante(restaurante));
        menu.setHandler(2, () -> adicionarFuncionario(restaurante.getId()));
        menu.setHandler(3, () -> selecionarFuncionario(restaurante.getId()));
        menu.setHandler(4, () -> verPostosTrabalho(restaurante.getId()));
        menu.setHandler(5, () -> verPedidosRestaurante(restaurante.getId()));
        menu.setHandler(6, () -> gerirStocksRestaurante(restaurante.getId()));
        menu.setHandler(7, () -> enviarComunicado(restaurante.getId()));

        menu.run();
    }

    private void verEstatisticasRestaurante(Restaurante r) {
        System.out.println("ESTATISTICAS DO RESTAURANTE - " + r.getLocalizacao());
        EstatisticasRestaurante estatisticasRestaurante = this.sistemaRestaurantes.getEstatisticasRestaurante(r.getId());

        System.out.println("Tempo médio de espera: " + estatisticasRestaurante.getTempoMedioEspera() + " segundos");
        System.out.println("Número total de pedidos: " + estatisticasRestaurante.getTotalPedidos());
        System.out.println("Faturação: " + estatisticasRestaurante.getFaturacao() + "€");
    }

    private void adicionarFuncionario(String restauranteId) {
        System.out.println("ADICIONAR FUNCIONÁRIO");
        System.out.print("Introduza o nome: ");
        String nome = scanner.nextLine();
        System.out.print("Introduza um username: ");
        String username = scanner.nextLine();
        System.out.print("Introduza uma password: ");
        String password = scanner.nextLine();
        System.out.print("Introduza o contacto: ");
        String contacto = scanner.nextLine();
        System.out.print("Introduza o cargo do funcionário (ADMINISTRADOR/GESTOR_RESTAURANTE/STAFF_RESTAURANTE): ");
        String cargoFuncionario = scanner.nextLine();

        if (!(Objects.equals(cargoFuncionario, "ADMINISTRADOR") || Objects.equals(cargoFuncionario, "GESTOR_RESTAURANTE") || Objects.equals(cargoFuncionario, "STAFF_RESTAURANTE"))) {
            System.out.println("Tipo inválido!");
            return;
        }

        Funcionario f =  new Funcionario(nome, contacto, username, password, CargoFuncionario.valueOf(cargoFuncionario));

        this.sistemaRestaurantes.adicionaFuncionario(f, restauranteId);

    }

    private void selecionarFuncionario(String restauranteId) {
        List<Funcionario> funcionarios = this.sistemaRestaurantes.getFuncionariosRestaurante(restauranteId);

        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum Funcionário encontrado!");
            return;
        }

        String[] nomesFuncionarios = funcionarios.stream().map(Funcionario::getNome).toArray(String[]::new);
        MenuUI menu = new MenuUI("Selecionar Funcionário", nomesFuncionarios);

        for (int i = 0; i < nomesFuncionarios.length; i++) {
            int index = i;
            menu.setHandler(index + 1, () -> selecionarPostoTrabalho(restauranteId, funcionarios.get(index).getId()));
        }

        menu.runOnce();
    }

    private void selecionarPostoTrabalho (String restauranteId, String funcionarioId) {
        List<PostoTrabalho> postosTrabalho = this.sistemaRestaurantes.getPostosTrabalho(restauranteId);

        if (postosTrabalho.isEmpty()) {
            System.out.println("Nenhum Posto de Trabalho encontrado!");
            return;
        }

        String[] nomesPostos = postosTrabalho.stream().map(PostoTrabalho::getNome).toArray(String[]::new);
        MenuUI menu = new MenuUI("Selecionar Posto de Trabalho", nomesPostos);

        for (int i = 0; i < nomesPostos.length; i++) {
            int index = i;
            menu.setHandler(index + 1, () -> {
                this.sistemaRestaurantes.atribuiPostoTrabalho(restauranteId, funcionarioId, postosTrabalho.get(index).getId());
                System.out.println("Atribuido ao posto de trabalho!");
            });
        }

        menu.runOnce();
    }

    private void verPostosTrabalho(String restauranteId) {
        List<PostoTrabalho> postosTrabalho = this.sistemaRestaurantes.getPostosTrabalho(restauranteId);

        if (postosTrabalho.isEmpty()) {
            System.out.println("Nenhum Posto de Trabalho encontrado!");
            return;
        }

        for (PostoTrabalho pt : postosTrabalho) {
            System.out.print("* " + pt.getNome());
            String fId = pt.getFuncionarioId();
            if (fId != null) {
                Funcionario f =  this.sistemaRestaurantes.getFuncionario(fId);
                System.out.print(" - Funcionário: " + f.getNome());

            }
            System.out.print("\n");
        }
    }

    private void verPedidosRestaurante(String restauranteId) {
        List<Pedido> pedidosAtuais = this.sistemaRestaurantes.getPedidosRestaurante(restauranteId);

        if (pedidosAtuais.isEmpty()) {
            System.out.println("Sem pedidos!");
            return;
        }

        System.out.println("--------------------");
        System.out.println();

        for (Pedido pedido : pedidosAtuais) {
            System.out.print(pedido);
            printProdutosPedido(pedido.getProdutos());
            System.out.print("\n");
            System.out.println("--------------------");
            System.out.println();
        }
        System.out.print("\n");
    }

    private void printProdutosPedido(Map<String,Integer> produtos) {
        for (Map.Entry<String,Integer> entry : produtos.entrySet()) {
            System.out.println(this.sistemaRestaurantes.getProduto(entry.getKey()) + " - " + entry.getValue());
        }
    }

    private void gerirStocksRestaurante(String restauranteId) {
        MenuUI menu = new MenuUI("Gerir Restaurante", new String[] {
                "Ver Stock",
                "Adicionar Stock",
        });

        menu.setHandler(1, () -> mostrarInventario(restauranteId));
        menu.setHandler(2, () -> adicionarStock(restauranteId));

        menu.run();
    }

    private void mostrarInventario(String restauranteId) {
        Restaurante r = this.sistemaRestaurantes.getRestaurante(restauranteId);
        Map<String, Integer> stocks = r.getArmazem().getInventario();

        System.out.println("Ingrediente | Quantidade");
        for (Map.Entry<String, Integer> entry : stocks.entrySet()) {
            String nome = this.sistemaRestaurantes.getIngrediente(entry.getKey()).getNome();
            System.out.println(nome + " | " + entry.getValue());
        }
    }

    private void adicionarStock(String restauranteId) {
        List<Ingrediente> ingredientes = this.sistemaRestaurantes.getIngredientes();

        if (ingredientes.isEmpty()) {
            System.out.println("Nenhum Ingrediente encontrado!");
            return;
        }

        String[] nomesIngredientes = ingredientes.stream().map(Ingrediente::getNome).toArray(String[]::new);
        MenuUI menu = new MenuUI("Selecionar Ingrediente", nomesIngredientes);

        for (int i = 0; i < nomesIngredientes.length; i++) {
            int index = i;
            menu.setHandler(index + 1, () -> {
                System.out.print("Indique a quantidade de stock a adicionar: ");
                int quantidade = scanner.nextInt();
                this.sistemaRestaurantes.adicionaStockIngrediente(restauranteId, ingredientes.get(index).getId(), quantidade);
                System.out.println("Stock adicionado com sucesso!");
            });
        }

        menu.run();
    }

    private void enviarComunicado(String restauranteId) {
        System.out.print("Intoduza a mensagem a enviar aos funcionários: ");
        String msg = scanner.nextLine();

        this.sistemaRestaurantes.enviaComunicado(restauranteId, msg);

        System.out.println("Mensagem envidada!");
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

    private void verProdutos() {
        List<Produto> produtos = this.sistemaRestaurantes.getTodosProdutos();

        if (produtos.isEmpty()) {
            System.out.println("Nenhum Produto encontrado!");
            return;
        }

        int i = 1;
        for (Produto p: produtos) {
            System.out.println(i + ". " + p);
            i++;
        }
    }

    private void adicionarProduto() {
        System.out.println("ADICIONAR PRODUTO");

        String tipoStr = null;
        while (tipoStr == null) {
            System.out.print("Introduza o tipo do produto (Produto/Bebida/Menu): ");
            tipoStr = scanner.nextLine();

            if (!(Objects.equals(tipoStr, "Produto") || Objects.equals(tipoStr, "Bebida") || Objects.equals(tipoStr, "Menu"))) {
                System.out.println("Tipo Inválido!");
                tipoStr = null;
            }
        }


        String[] tipo = {tipoStr};

        if (tipo[0] == null) {
            return;
        }

        System.out.print("Introduza o nome: ");
        String nome = scanner.nextLine();

        double preco;
        int peso;
        try {
            System.out.print("Introduza o preço: ");
            preco = scanner.nextDouble();
        } catch (InputMismatchException e) {
            System.out.println("Input inválido!");
            return;
        }

        scanner.nextLine();

        Produto p = null;
        List<Alergenio> alergenios = new ArrayList<>();

        if (tipo[0].equals("Menu")) {
            List<Produto> produtosMenu = adicionarProdutosMenu();
            p = new Menu(nome, preco, 0, alergenios, produtosMenu);
        } else {
            try {
                System.out.print("Introduza o peso, em gramas: ");
                peso = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Input inválido!");
                return;
            }

            alergenios = selecionarAlergenios();
            Map<String,Integer> ingredientesMap = selecionarIngredientes();
            List<EstagioPreparacao> estagios;
            if (ingredientesMap == null) {
                estagios = null;
            } else {
                estagios = adicionarEstagios(ingredientesMap.keySet().stream().toList());
            }
            List<IngredienteProduto> ingredientes = new ArrayList<>();

            for (Map.Entry<String,Integer> ingrediente: ingredientesMap.entrySet()) {
                ingredientes.add(new IngredienteProduto(ingrediente.getValue(), this.sistemaRestaurantes.getIngrediente(ingrediente.getKey())));
            }
            if (tipo[0].equals("Produto")) {
                p = new Produto(nome, preco, peso, alergenios, ingredientes, estagios);
            } else if (tipo[0].equals("Bebida")) {
                p = new Bebida(nome, preco, peso, alergenios, ingredientes, estagios);
            }
        }

        this.sistemaRestaurantes.adicionaProduto(p);
        System.out.println("Produto adicionado!");
    }

    private Map<String,Integer> selecionarIngredientes() {
        Map<String,Integer> res = new HashMap<>();

        List<Ingrediente> ingredientes = this.sistemaRestaurantes.getIngredientes();

        if (ingredientes.isEmpty()) {
            System.out.println("Nenhum Ingrediente encontrado!");
            return null;
        }

        String[] nomesIngredientes = ingredientes.stream().map(Ingrediente::getNome).toArray(String[]::new);
        MenuUI menu = new MenuUI("Adicionar Ingredientes", nomesIngredientes);

        for (int i = 0; i < nomesIngredientes.length; i++) {
            int index = i;
            menu.setHandler(index + 1, () -> {
                if (res.containsKey(ingredientes.get(index).getId())) {
                    System.out.println("Ingrediente já adicionado!");
                } else {
                    System.out.print("Introduza a quantidade: ");
                    int quantidade = scanner.nextInt();
                    scanner.nextLine();
                    res.put(ingredientes.get(index).getId(), quantidade);
                    System.out.println("Ingrediente adicionado!");
                }
            });
        }

        menu.run();

        return res;
    }

    private List<Alergenio> selecionarAlergenios() {
        List<Alergenio> res = new ArrayList<>();

        List<Alergenio> alergenios = this.sistemaRestaurantes.getAlergenios();

        if (alergenios.isEmpty()) {
            System.out.println("Nenhum Alergénio encontrado!");
            return null;
        }

        String[] nomesAlergenios = alergenios.stream().map(Alergenio::getNome).toArray(String[]::new);
        MenuUI menu = new MenuUI("Adicionar Alergénios", nomesAlergenios);

        for (int i = 0; i < nomesAlergenios.length; i++) {
            int index = i;
            menu.setHandler(index + 1, () -> {
                if (res.contains(alergenios.get(index))) {
                    System.out.println("Alergénio já adicionado!");
                } else {
                    res.add(alergenios.get(index));
                    System.out.println("Alergénio adicionado!");
                }
            });
        }

        menu.run();

        return res;
    }

    private List<EstagioPreparacao> adicionarEstagios (List<String> ingredientesProduto) {
        boolean continuar = true;
        List<EstagioPreparacao> res = new ArrayList<>();

        while (continuar) {
            System.out.println("ADICIONAR ESTÁGIO PREPARAÇÃO");
            System.out.print("Introduza o nome (ex: Grelhar Carne): ");
            String nome = scanner.nextLine();
            System.out.print("Introduza o posto de trabalho (Grelha/Forno/Fritadeira/Preparação): ");
            String posto = scanner.nextLine();
            System.out.print("Introduza o tempo estimado (segundos): ");
            int tempo = scanner.nextInt();
            scanner.nextLine();
            String ingrediente = selecionarIngrediente(ingredientesProduto);

            res.add(new EstagioPreparacao(nome, posto, tempo, ingrediente));

            System.out.print("Adicionar outro estágio? (S/N): ");
            continuar = scanner.nextLine().equalsIgnoreCase("s");
        }

        return res;
    }

    private String selecionarIngrediente (List<String> ingredientesProduto) {
        if (ingredientesProduto.isEmpty()) {
            System.out.println("Nenhum Ingrediente associado ao Produto!");
            return null;
        }

        final String[] ingredienteSelecionado = {null};

        String[] nomesIngredientes = ingredientesProduto.stream()
                .map(id -> this.sistemaRestaurantes.getIngrediente(id).getNome())
                .toArray(String[]::new);
        MenuUI menu = new MenuUI("Selecionar Ingrediente", nomesIngredientes);

        for (int i = 0; i < nomesIngredientes.length; i++) {
            int index = i;
            menu.setHandler(index + 1, () -> ingredienteSelecionado[0] = ingredientesProduto.get(index));
        }

        menu.run();

        return ingredienteSelecionado[0];
    }

    private List<Produto> adicionarProdutosMenu () {
        List<Produto> res = new ArrayList<>();

        List<Produto> produtos = this.sistemaRestaurantes.getTodosProdutos();

        if (produtos.isEmpty()) {
            System.out.println("Nenhum Produto encontrado!");
            return null;
        }

        produtos = produtos.stream().filter(p -> !(p instanceof Menu)).toList();

        String[] nomesProdutos = produtos.stream().map(Produto::getNome).toArray(String[]::new);
        MenuUI menu = new MenuUI("Adicionar Produtos", nomesProdutos);

        for (int i = 0; i < nomesProdutos.length; i++) {
            int index = i;
            List<Produto> finalProdutos = produtos;
            menu.setHandler(index + 1, () -> {
                if (res.contains(finalProdutos.get(index))) {
                    System.out.println("Produto já adicionado!");
                } else {
                    res.add(finalProdutos.get(index));
                    System.out.println("Produto adicionado!");
                }
            });
        }

        menu.run();

        return res;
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

        for (Ingrediente ingrediente : ingredientes) {
            System.out.println("* " + ingrediente.getNome());
        }
    }

    private void verAlergenios() {
        List<Alergenio> alergenios = this.sistemaRestaurantes.getAlergenios();

        if (alergenios.isEmpty()) {
            System.out.println("Nenhum Alergénio encontrado!");
            return;
        }

        for (Alergenio alergenio : alergenios) {
            System.out.println("* " + alergenio.getNome());
        }
    }

    private void adicionarIngrediente() {
        System.out.println("ADICIONAR INGREDIENTE");
        System.out.print("Introduza o nome do ingrediente: ");
        String nome = scanner.nextLine();

        this.sistemaRestaurantes.adicionaIngrediente(nome);
    }

    private void adicionarAlergenio() {
        System.out.println("ADICIONAR ALGERGÉNIO");
        System.out.print("Introduza o nome do alergénio: ");
        String nome = scanner.nextLine();

        this.sistemaRestaurantes.adicionaAlergenio(nome);
    }
}
