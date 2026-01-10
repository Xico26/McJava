package io.github.xico26.ui;

import io.github.xico26.sistemarestaurantes.ISistemaRestaurantes;
import io.github.xico26.sistemarestaurantes.pedidos.Pedido;
import io.github.xico26.sistemarestaurantes.pedidos.processamento.EstadoTarefa;
import io.github.xico26.sistemarestaurantes.pedidos.processamento.Tarefa;

import java.util.ArrayList;
import java.util.List;

public class DisplayFuncionario {
    private final ISistemaRestaurantes sistemaRestaurantes;
    private final String restauranteId;
    private final String funcionarioId;
    private final String postoTrabalhoId;

    public DisplayFuncionario (ISistemaRestaurantes sistemaRestaurantes, String restauranteId, String funcionarioId, String postoTrabalhoId) {
        this.sistemaRestaurantes = sistemaRestaurantes;
        this.restauranteId = restauranteId;
        this.funcionarioId = funcionarioId;
        this.postoTrabalhoId = postoTrabalhoId;
    }

    public void run() {
        System.out.println("Olá, " + this.sistemaRestaurantes.getFuncionario(funcionarioId).getNome() + "!");
        String msg = this.sistemaRestaurantes.getComunicado(this.restauranteId);
        if (msg != null) {
            System.out.println("COMUNICADOS AO STAFF");
            System.out.println(msg);
            System.out.println("--------------------");
        }
        this.displayPedidos();
        System.out.println("A sair...");
    }

    private void displayPedidos() {
        List<Tarefa> tarefasPendentes = new ArrayList<>(this.sistemaRestaurantes.getTarefasPendentes(restauranteId, postoTrabalhoId));

        if (tarefasPendentes.isEmpty()) {
            System.out.println("Sem tarefas pendentes!");
            return;
        }

        tarefasPendentes.sort((t1, t2) -> {
            Pedido p1 = this.sistemaRestaurantes.getPedido(t1.getPedidoId(), this.restauranteId);
            Pedido p2 = this.sistemaRestaurantes.getPedido(t2.getPedidoId(), this.restauranteId);

            if (p1 == null || p2 == null) {
                return 0;
            }
            int o1 = p1.getPosicaoOrdem();
            int o2 = p2.getPosicaoOrdem();

            return Integer.compare(o1, o2);
        });

        ArrayList<String> linhasTarefas = new ArrayList<>();

        for (Tarefa t : tarefasPendentes) {
            StringBuilder sb = new StringBuilder();

            Pedido p = this.sistemaRestaurantes.getPedido(t.getPedidoId(), this.restauranteId);

            sb.append("Pedido ")
                    .append(p.getNumero())
                    .append(" - ")
                    .append(t.getNome())
                    .append(" - Posição na ordem: ")
                    .append(p.getPosicaoOrdem());

            linhasTarefas.add(sb.toString());
        }

        String[] arrayStrings = linhasTarefas.toArray(String[]::new);
        MenuUI menu = new MenuUI("FILA DE PEDIDOS", arrayStrings);

        for (int i = 0; i < arrayStrings.length; i++) {
            int index = i;
            menu.setHandler(index + 1, () -> {
                Tarefa t = tarefasPendentes.get(index);
                menuTarefa(t, t.getPedidoId());
            });
        }

        menu.runOnce();
    }

    private void menuTarefa(Tarefa t, String pedidoId) {
        System.out.println("Pedido atual: " + pedidoId);
        System.out.println("Notas:" + this.sistemaRestaurantes.getPedido(pedidoId, this.restauranteId).getNotasPedido());

        MenuUI menu = new MenuUI("Selecione o que fazer", new String[] {
                "Iniciar Tarefa",
                "Concluir Tarefa",
                "Atrasar Pedido"
        });

        menu.setPreCondition(1, () -> t.getEstado().equals(EstadoTarefa.PENDENTE));
        menu.setPreCondition(2, () -> t.getEstado().equals(EstadoTarefa.EM_EXECUCAO));

        menu.setHandler(1, () -> {
            t.iniciarTarefa();
            System.out.println("Tarefa iniciada!");
            displayPedidos();
        });

        menu.setHandler(2, () -> {
            boolean res = this.sistemaRestaurantes.concluirTarefa(t, this.restauranteId);
            System.out.println("Tarefa concluída!");

            if (res) {
                System.out.println("Pedido concluído!");
            }
        });
        menu.setHandler(3, () -> {
            this.sistemaRestaurantes.atrasaPedido(pedidoId, this.restauranteId);
            System.out.println("Pedido atrasado!");
        });

        menu.runOnce();
    }

}
