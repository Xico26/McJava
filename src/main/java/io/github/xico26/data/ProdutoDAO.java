package io.github.xico26.data;

import io.github.xico26.sistemarestaurantes.ingredientes.Alergenio;
import io.github.xico26.sistemarestaurantes.ingredientes.Ingrediente;
import io.github.xico26.sistemarestaurantes.produtos.*;

import java.sql.*;
import java.util.*;

public class ProdutoDAO implements Map<String, Produto> {
    private static ProdutoDAO singleton = null;

    public static ProdutoDAO getInstance() {
        if (ProdutoDAO.singleton == null) {
            ProdutoDAO.singleton = new ProdutoDAO();
        }
        return ProdutoDAO.singleton;
    }

    private ProdutoDAO () {

    }

    @Override
    public int size() {
        int i = 0;
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             Statement stm = conn.createStatement();
             ResultSet rs = stm.executeQuery("SELECT count(*) FROM Produto")) {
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
             PreparedStatement pstm = conn.prepareStatement("SELECT id FROM Produto WHERE id=?")) {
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
        Produto produto = (Produto) value;
        return this.containsKey(produto.getId());
    }

    public Produto get(Object key) {
        Produto p = null;
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD)) {
            String sql = "SELECT * FROM Produto WHERE id = ?";
            try (PreparedStatement pstm = conn.prepareStatement(sql)) {
                pstm.setString(1, key.toString());
                try (ResultSet rs = pstm.executeQuery()) {
                    if (rs.next()) {
                        String tipo = rs.getString("tipo");
                        switch (tipo) {
                            case "PRODUTO":
                                p = new Produto();
                                break;
                            case "MENU":
                                p = new Menu();
                                ((Menu) p).setProdutos(getProdutosMenu(conn, rs.getString("id")));
                                break;
                            case "BEBIDA":
                                p = new Bebida();
                                break;
                        }

                        p.setId(rs.getString("id"));
                        p.setNome(rs.getString("nome"));
                        p.setPreco(rs.getDouble("preco"));
                        p.setPeso(rs.getInt("peso"));

                        p.setIngredientes(getIngredientes(conn, p.getId()));
                        p.setAlergenios(getAlergenios(conn, p.getId()));
                        p.setEstagiosPreparacao(getEstagios(conn, p.getId()));
                    }
                }
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return p;
    }

    private List<Produto> getProdutosMenu(Connection conn, String menuId) throws SQLException {
        List<Produto> produtosMenu = new ArrayList<>();
        String sql = "SELECT produto_id FROM Produto_Menu WHERE menu_id = ?";

        try (PreparedStatement pstm = conn.prepareStatement(sql)) {
            pstm.setString(1, menuId);
            try (ResultSet rs = pstm.executeQuery()) {
                while (rs.next()) {
                    String produtoId = rs.getString("produto_id");

                    Produto p = this.get(produtoId);

                    if (p != null) {
                        produtosMenu.add(p);
                    }
                }
            }
        }
        return produtosMenu;
    }

    @Override
    public Produto put(String key, Produto value) {
        Produto previous = this.get(key);

        String tipoStr = "PRODUTO";
        if (value instanceof Menu) {
            tipoStr = "MENU";
        }
        else if (value instanceof Bebida) {
            tipoStr = "BEBIDA";
        }

        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD)) {
            conn.setAutoCommit(false);

            String sql = "INSERT INTO Produto (id, nome, preco, peso, tipo) VALUES (?, ?, ?, ?, ?) " +
                    "ON CONFLICT (id) DO UPDATE SET nome=EXCLUDED.nome, preco=EXCLUDED.preco, peso = EXCLUDED.peso, tipo=EXCLUDED.tipo";
            try (PreparedStatement pstm = conn.prepareStatement(sql)) {
                pstm.setString(1, value.getId());
                pstm.setString(2, value.getNome());
                pstm.setDouble(3, value.getPreco());
                pstm.setInt(4, value.getPeso());
                pstm.setString(5, tipoStr);
                pstm.executeUpdate();
            }

            if (!(value instanceof Menu)) {
                try (PreparedStatement del = conn.prepareStatement("DELETE FROM Ingrediente_Produto WHERE produto_id=?")) {
                    del.setString(1, value.getId());
                    del.executeUpdate();
                }
                String insIng = "INSERT INTO Ingrediente_Produto (produto_id, ingrediente_id, quantidade) VALUES (?, ?, ?)";
                try (PreparedStatement pstm = conn.prepareStatement(insIng)) {
                    for (IngredienteProduto ip : value.getIngredientes()) {
                        pstm.setString(1, value.getId());
                        pstm.setString(2, ip.getIngrediente().getId());
                        pstm.setInt(3, ip.getQuantidade());
                        pstm.executeUpdate();
                    }
                }

                try (PreparedStatement del = conn.prepareStatement("DELETE FROM Alergenio_Produto WHERE produto_id=?")) {
                    del.setString(1, value.getId());
                    del.executeUpdate();
                }
                String insAlerg = "INSERT INTO Alergenio_Produto (produto_id, alergenio_id) VALUES (?, ?)";
                try (PreparedStatement pstm = conn.prepareStatement(insAlerg)) {
                    for (Alergenio a: value.getAlergenios()) {
                        pstm.setString(1, value.getId());
                        pstm.setString(2, a.getId());
                        pstm.executeUpdate();
                    }
                }

                try (PreparedStatement del = conn.prepareStatement("DELETE FROM Estagio_Preparacao WHERE produto_id=?")) {
                    del.setString(1, value.getId());
                    del.executeUpdate();
                }
                String insEst = "INSERT INTO Estagio_Preparacao (id, produto_id, nome, posto_trabalho, duracao_estimada, ingrediente_id, quantidade) VALUES (?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement pstm = conn.prepareStatement(insEst)) {
                    for (EstagioPreparacao ep: value.getEstagiosPreparacao()) {
                        pstm.setString(1, ep.getId());
                        pstm.setString(2, value.getId());
                        pstm.setString(3, ep.getNome());
                        pstm.setString(4, ep.getPostoTrabalho());
                        pstm.setInt(5, ep.getDuracao());
                        pstm.setString(6, ep.getIngredienteId());
                        pstm.setInt(7, ep.getQuantidade());
                        pstm.executeUpdate();
                    }
                }
            }

            if (value instanceof Menu) {
                guardarProdutosMenu(conn, (Menu) value);
            }

            conn.commit();
        } catch (SQLException e) { throw new RuntimeException(e); }
        return previous;
    }

    private void guardarProdutosMenu(Connection conn, Menu m) throws SQLException {
        try (PreparedStatement del = conn.prepareStatement("DELETE FROM Produto_Menu WHERE menu_id = ?")) {
            del.setString(1, m.getId());
            del.executeUpdate();
        }
        try (PreparedStatement ins = conn.prepareStatement("INSERT INTO Produto_Menu (menu_id, produto_id) VALUES (?, ?)")) {
            for (Produto p : m.getProdutos()) {
                ins.setString(1, m.getId());
                ins.setString(2, p.getId());
                ins.executeUpdate();
            }
        }
    }

    private List<IngredienteProduto> getIngredientes(Connection conn, String prodId) throws SQLException {
        List<IngredienteProduto> list = new ArrayList<>();
        String sql = "SELECT * FROM Ingrediente_Produto WHERE produto_id = ?";
        try (PreparedStatement pstm = conn.prepareStatement(sql)) {
            pstm.setString(1, prodId);
            try (ResultSet rs = pstm.executeQuery()) {
                while (rs.next()) {
                    Ingrediente ing = IngredienteDAO.getInstance().get(rs.getString("ingrediente_id"));
                    int qtd = rs.getInt("quantidade");
                    list.add(new IngredienteProduto(qtd, ing));
                }
            }
        }
        return list;
    }

    private List<Alergenio> getAlergenios(Connection conn, String prodId) throws SQLException {
        List<Alergenio> list = new ArrayList<>();
        String sql = "SELECT a.* FROM Alergenio a JOIN Alergenio_Produto ap ON a.id = ap.alergenio_id WHERE ap.produto_id = ?";
        try (PreparedStatement pstm = conn.prepareStatement(sql)) {
            pstm.setString(1, prodId);
            try (ResultSet rs = pstm.executeQuery()) {
                while (rs.next()) {
                    Alergenio a = new Alergenio(rs.getString("nome"));
                    a.setId(rs.getString("id"));
                    list.add(a);
                }
            }
        }
        return list;
    }

    private List<EstagioPreparacao> getEstagios(Connection conn, String prodId) throws SQLException {
        List<EstagioPreparacao> list = new ArrayList<>();
        String sql = "SELECT * FROM Estagio_Preparacao WHERE produto_id = ?";
        try (PreparedStatement pstm = conn.prepareStatement(sql)) {
            pstm.setString(1, prodId);
            try (ResultSet rs = pstm.executeQuery()) {
                while (rs.next()) {
                    String nome = rs.getString("nome");
                    String postoTrabalho =  rs.getString("posto_trabalho");
                    String ingredienteId = rs.getString("ingrediente_id");
                    int duracao = rs.getInt("duracao_estimada");
                    EstagioPreparacao ep = new EstagioPreparacao(nome, postoTrabalho, duracao, ingredienteId);
                    ep.setId(rs.getString("id"));
                    ep.setQuantidade(rs.getInt("quantidade"));

                    list.add(ep);
                }
            }
        }
        return list;
    }

    @Override
    public Produto remove(Object key) {
        Produto p = this.get(key);
        if (p != null) {
            try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
                 PreparedStatement pstm = conn.prepareStatement("DELETE FROM Produto WHERE id = ?")) {
                pstm.setString(1, key.toString());
                pstm.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        return p;
    }

    @Override
    public void putAll(Map<? extends String, ? extends Produto> m) {
        for (Produto produto : m.values()) {
            this.put(produto.getId(), produto);
        }
    }

    @Override
    public void clear() {
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             Statement stm = conn.createStatement()) {
            stm.executeUpdate("TRUNCATE Produto CASCADE");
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
    public Collection<Produto> values() {
        Collection<Produto> res = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             Statement stm = conn.createStatement();
             ResultSet rs = stm.executeQuery("SELECT id FROM Produto")) {
            while (rs.next()) {
                String id = rs.getString("id");
                res.add(this.get(id));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return res;
    }

    @Override
    public Set<Entry<String, Produto>> entrySet() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public List<Produto> getTodos() {
        List<Produto> lista = new ArrayList<>();
        String sql = "SELECT id FROM Produto";

        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             PreparedStatement pstm = conn.prepareStatement(sql);
             ResultSet rs = pstm.executeQuery()) {

            while (rs.next()) {
                lista.add(this.get(rs.getString("id")));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }
}
