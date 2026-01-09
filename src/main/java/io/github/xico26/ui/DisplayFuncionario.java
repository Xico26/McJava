package io.github.xico26.ui;

import io.github.xico26.sistemarestaurantes.ISistemaRestaurantes;
import io.github.xico26.sistemarestaurantes.pedidos.Pedido;
import io.github.xico26.sistemarestaurantes.pedidos.processamento.Tarefa;

import java.util.ArrayList;
import java.util.List;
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

    public void run() {
        System.out.println("Olá, " + this.sistemaRestaurantes.getFuncionario(funcionarioId).getNome() + "!");
        this.displayPedidos();
        System.out.println("A sair...");
    }

    private void displayPedidos() {
        List<Tarefa> tarefasPendentes = this.sistemaRestaurantes.getTarefasPendentes(restauranteId, postoTrabalhoId);

        ArrayList<String> linhasTarefas = new ArrayList<>();

        for (Tarefa t : tarefasPendentes) {
            StringBuilder sb = new StringBuilder();

            sb.append("Pedido ").append(t.getPedidoId()).append(" - ").append(t.getNome()).append("\n");

            linhasTarefas.add(sb.toString());
        }

        String[] arrayStrings = linhasTarefas.toArray(String[]::new);
        MenuUI menu = new MenuUI("FILA DE PEDIDOS", arrayStrings);

        for (int i = 0; i < arrayStrings.length; i++) {
            int index = i;
            menu.setHandler(index + 1, () -> this.sistemaRestaurantes.concluirTarefa(tarefasPendentes.get(index), this.restauranteId));
            System.out.println("Tarefa concluída!");
        }

        menu.run();
    }

}
