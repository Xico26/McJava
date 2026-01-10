package io.github.xico26.data;

import io.github.xico26.sistemarestaurantes.pedidos.*;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.*;

public class PedidoDAO implements Map<String, Pedido> {
    private static PedidoDAO singleton = null;

    public static PedidoDAO getInstance() {
        if (PedidoDAO.singleton == null) {
            PedidoDAO.singleton = new PedidoDAO();
        }
        return PedidoDAO.singleton;
    }

    private PedidoDAO () {

    }

    @Override
    public int size() {
        int i = 0;
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             Statement stm = conn.createStatement();
             ResultSet rs = stm.executeQuery("SELECT count(*) FROM Pedido")) {
            if(rs.next()) {
                i = rs.getInt(1);
            }
        }
        catch (Exception e) {
            // Erro a criar tabela...
            e.printStackTrace();
            throw new NullPointerException(e.getMessage());
        }
        return i;
    }

    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }

    @Override
    public boolean containsKey(Object key) {
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             PreparedStatement pstm = conn.prepareStatement("SELECT id FROM Pedido WHERE id=?")) {
            pstm.setString(1, key.toString());
            try (ResultSet rs = pstm.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean containsValue(Object value) {
        Pedido p = (Pedido) value;
        return this.containsKey(p.getId());
    }

    @Override
    public Pedido get(Object key) {
        Pedido p = null;
        String sql = "SELECT * FROM Pedido WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             PreparedStatement pstm = conn.prepareStatement(sql)) {

            pstm.setString(1, key.toString());
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    p = new Pedido();
                    p.setId(rs.getString("id"));
                    p.setNifCliente(rs.getString("nif_cliente"));
                    p.setNotasPedido(rs.getString("notas_pedido"));
                    p.setDataPedido(rs.getObject("data_pedido", LocalDateTime.class));
                    p.setTempoEfetivo(rs.getInt("tempo_efetivo"));

                    p.setTipoEntrega(TipoEntrega.valueOf(rs.getString("tipo_entrega")));
                    p.setEstadoPedido(EstadoPedido.valueOf(rs.getString("estado_pedido")));

                    String pagId = rs.getString("pagamento_id");
                    if (pagId != null) {
                        p.setPagamento(getPagamentoPedido(conn, pagId));
                    }

                    p.setRestauranteId(rs.getString("restaurante_id"));

                    p.setProdutos(getProdutosDoPedido(conn, p.getId()));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return p;
    }

    private Map<String,Integer> getProdutosDoPedido(Connection conn, String pedidoId) throws SQLException {
        Map<String,Integer> prods = new HashMap<>();
        String sql = "SELECT produto_id, quantidade FROM Produtos_Pedido WHERE pedido_id = ?";
        try (PreparedStatement pstm = conn.prepareStatement(sql)) {
            pstm.setString(1, pedidoId);
            try (ResultSet rs = pstm.executeQuery()) {
                while (rs.next()) {
                    prods.put(rs.getString("produto_id"), rs.getInt("quantidade"));
                }
            }
        }
        return prods;
    }

    private Pagamento getPagamentoPedido (Connection conn, String pagamentoId) {
        Pagamento pagamento = null;
        String sql = "SELECT * FROM Pagamento WHERE id = ?";
        try (PreparedStatement pstm = conn.prepareStatement(sql)) {
            pstm.setString(1, pagamentoId);
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    double valor = rs.getDouble("valor");
                    String metodo = rs.getString("metodo");

                    pagamento = new Pagamento(valor, MetodoPagamento.valueOf(metodo));

                    pagamento.setId(rs.getString("id"));
                    pagamento.setEfetuado(rs.getBoolean("efetuado"));
                    pagamento.setData(rs.getObject("data_pagamento", LocalDateTime.class));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return pagamento;
    }

    @Override
    public Pedido put(String key, Pedido value) {
        Pedido res = this.get(key);
        String sqlPedido = """
            INSERT INTO Pedido (id, nif_cliente, notas_pedido, data_pedido, tempo_efetivo, tipo_entrega, estado_pedido, pagamento_id, restaurante_id)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
            ON CONFLICT (id) DO UPDATE SET
                nif_cliente = EXCLUDED.nif_cliente,
                notas_pedido = EXCLUDED.notas_pedido,
                estado_pedido = EXCLUDED.estado_pedido,
                tempo_efetivo = EXCLUDED.tempo_efetivo,
                pagamento_id = EXCLUDED.pagamento_id,
                restaurante_id = EXCLUDED.restaurante_id;
            """;

        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD)) {
            conn.setAutoCommit(false);

            if (value.getPagamento() != null) {
                this.putPagamento(conn, value.getPagamento());
            }

            try (PreparedStatement pstm = conn.prepareStatement(sqlPedido)) {
                pstm.setString(1, value.getId());
                pstm.setString(2, value.getNifCliente());
                pstm.setString(3, value.getNotasPedido());
                pstm.setObject(4, value.getDataPedido());
                pstm.setInt(5, value.getTempoEfetivo());
                pstm.setString(6, value.getTipoEntrega().toString());
                pstm.setString(7, value.getEstadoPedido().toString());
                pstm.setString(8, value.getPagamento() != null ? value.getPagamento().getId() : null);
                pstm.setString(9, value.getRestauranteId());
                pstm.executeUpdate();
            }

            try (PreparedStatement pstmDel = conn.prepareStatement("DELETE FROM Produtos_Pedido WHERE pedido_id = ?")) {
                pstmDel.setString(1, value.getId());
                pstmDel.executeUpdate();
            }

            if (value.getProdutos() != null) {
                try (PreparedStatement pstmIns = conn.prepareStatement("INSERT INTO Produtos_Pedido (pedido_id, produto_id, quantidade) VALUES (?, ?, ?)")) {
                    for (Map.Entry<String, Integer> entry : value.getProdutos().entrySet()) {
                        pstmIns.setString(1, value.getId());
                        pstmIns.setString(2, entry.getKey());
                        pstmIns.setInt(3, entry.getValue());
                        pstmIns.executeUpdate();
                    }
                }
            }

            conn.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return res;
    }

    private Pagamento putPagamento (Connection conn, Pagamento pagamento) {
        Pagamento res = this.getPagamentoPedido(conn, pagamento.getId());
        String sql = "INSERT INTO Pagamento VALUES (?, ?, ?, ?, ?)" + "ON CONFLICT (id) DO UPDATE SET valor = EXCLUDED.valor, data_pagamento = EXCLUDED.data_pagamento, efetuado = EXCLUDED.efetuado, metodo = EXCLUDED.metodo";

        try (PreparedStatement pstm = conn.prepareStatement(sql)) {
            pstm.setString(1, pagamento.getId());
            pstm.setDouble(2, pagamento.getValor());
            pstm.setObject(3, pagamento.getData());
            pstm.setBoolean(4, pagamento.isEfetuado());
            pstm.setString(5, pagamento.getMetodoPagamento().toString());

            pstm.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return res;
    }

    @Override
    public Pedido remove(Object key) {
        Pedido p = this.get(key);
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             PreparedStatement pstm = conn.prepareStatement("DELETE FROM Pedido WHERE id = ?")) {
            pstm.setString(1, key.toString());
            pstm.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return p;
    }

    @Override
    public void putAll(Map<? extends String, ? extends Pedido> m) {
        for (Pedido pedido : m.values()) {
            this.put(pedido.getId(), pedido);
        }
    }

    @Override
    public void clear() {
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             Statement stm = conn.createStatement()) {
            stm.executeUpdate("TRUNCATE Pedido CASCADE");
        } catch (SQLException e) {
            // Database error!
            e.printStackTrace();
            throw new NullPointerException(e.getMessage());
        }
    }

    @Override
    public Set<String> keySet() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Collection<Pedido> values() {
        List<Pedido> res = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             Statement stm = conn.createStatement();
             ResultSet rs = stm.executeQuery("SELECT id FROM Pedido")) {
            while (rs.next()) {
                res.add(this.get(rs.getString("id")));
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return res;
    }

    @Override
    public Set<Entry<String, Pedido>> entrySet() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public List<Pedido> getPedidosByRestaurante(String restauranteId) {
        List<Pedido> res = new ArrayList<>();
        String sql = "SELECT id FROM Pedido WHERE restaurante_id = ?";

        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             PreparedStatement pstm = conn.prepareStatement(sql)) {

            pstm.setString(1, restauranteId);

            try (ResultSet rs = pstm.executeQuery()) {
                while (rs.next()) {
                    res.add(this.get(rs.getString("id")));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }

        return res;
    }
}
