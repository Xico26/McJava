package io.github.xico26.data;

import io.github.xico26.sistemarestaurantes.funcionarios.Funcionario;
import io.github.xico26.sistemarestaurantes.restaurante.Armazem;
import io.github.xico26.sistemarestaurantes.restaurante.PostoTrabalho;
import io.github.xico26.sistemarestaurantes.restaurante.Restaurante;

import java.sql.*;
import java.util.*;

public class RestauranteDAO implements Map<String, Restaurante> {
    private static RestauranteDAO singleton = null;

    public static RestauranteDAO getInstance() {
        if (RestauranteDAO.singleton == null) {
            RestauranteDAO.singleton = new RestauranteDAO();
        }
        return RestauranteDAO.singleton;
    }

    private RestauranteDAO () {

    }

    @Override
    public int size() {
        int i = 0;
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             Statement stm = conn.createStatement();
             ResultSet rs = stm.executeQuery("SELECT count(*) FROM Restaurante")) {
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
             PreparedStatement pstm = conn.prepareStatement("SELECT id FROM Restaurante WHERE id=?")) {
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
        Restaurante r = (Restaurante) value;
        return this.containsKey(r.getId());
    }

    @Override
    public Restaurante get(Object key) {
        Restaurante r = null;
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD)) {
            String sql = "SELECT * FROM Restaurante WHERE id = ?";
            try (PreparedStatement pstm = conn.prepareStatement(sql)) {
                pstm.setString(1, key.toString());
                try (ResultSet rs = pstm.executeQuery()) {
                    if (rs.next()) {
                        String loc = rs.getString("localizacao");
                        r = new Restaurante(loc);
                        r.setId(rs.getString("id"));
                        r.setGestorRestaurante(rs.getString("gestor_id"));
                        r.setComunicados(rs.getString("comunicados"));

                        r.setPostosTrabalho(getPostos(conn, r.getId()));
                        r.setArmazem(getArmazem(conn, r.getId()));
                        r.setFuncionarios(getFuncionariosRestaurante(rs.getString("id")));
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return r;
    }


    private Armazem getArmazem(Connection conn, String restId) throws SQLException {
        Armazem a = null;
        String sql = "SELECT * FROM Armazem WHERE restaurante_id = ?";
        try (PreparedStatement pstm = conn.prepareStatement(sql)) {
            pstm.setString(1, restId);
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    a = new Armazem();
                    a.setId(rs.getString("id"));
                    a.setInventario(getStock(conn, a.getId()));
                }
            }
        }
        return a;
    }

    private Map<String, Integer> getStock(Connection conn, String armId) throws SQLException {
        Map<String, Integer> stock = new HashMap<>();
        String sql = "SELECT ingrediente_id, quantidade FROM StockIngrediente WHERE armazem_id = ?";

        try (PreparedStatement pstm = conn.prepareStatement(sql)) {
            pstm.setString(1, armId);
            try (ResultSet rs = pstm.executeQuery()) {
                while (rs.next()) {
                    stock.put(rs.getString("ingrediente_id"), rs.getInt("quantidade"));
                }
            }
        }
        return stock;
    }

    public List<PostoTrabalho> getPostos(Connection conn, String restId) throws SQLException {
        List<PostoTrabalho> list = new ArrayList<>();
        String sql = "SELECT * FROM PostoTrabalho WHERE restaurante_id = ?";
        try (PreparedStatement pstm = conn.prepareStatement(sql)) {
            pstm.setString(1, restId);
            try (ResultSet rs = pstm.executeQuery()) {
                while (rs.next()) {
                    PostoTrabalho pt = new PostoTrabalho();
                    pt.setId(rs.getString("id"));
                    pt.setFuncionarioId(rs.getString("funcionario_id"));
                    pt.setNome(rs.getString("nome_posto"));
                    list.add(pt);
                }
            }
        }
        return list;
    }

    @Override
    public Restaurante put(String key, Restaurante value) {
        Restaurante res = this.get(key);
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD)) {
            conn.setAutoCommit(false);

            String sqlRest = "INSERT INTO Restaurante (id, localizacao, gestor_id, comunicados) VALUES (?, ?, ?, ?) " +
                    "ON CONFLICT (id) DO UPDATE SET localizacao=EXCLUDED.localizacao, " +
                    "gestor_id=EXCLUDED.gestor_id, comunicados=EXCLUDED.comunicados";
            try (PreparedStatement pstm = conn.prepareStatement(sqlRest)) {
                pstm.setString(1, value.getId());
                pstm.setString(2, value.getLocalizacao());
                pstm.setString(3, value.getGestorRestaurante());
                pstm.setString(4, value.getComunicados());
                pstm.executeUpdate();
            }

            putArmazem(conn, value.getId(), value.getArmazem());
            putPostos(conn, value.getId(), value.getPostosTrabalho());

            conn.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return res;
    }

    private void putArmazem(Connection conn, String restId, Armazem arm) throws SQLException {
        String sqlArm = "INSERT INTO Armazem (id, restaurante_id) VALUES (?, ?) " +
                "ON CONFLICT (id) DO UPDATE SET restaurante_id = EXCLUDED.restaurante_id";
        try (PreparedStatement pstm = conn.prepareStatement(sqlArm)) {
            pstm.setString(1, arm.getId());
            pstm.setString(2, restId);
            pstm.executeUpdate();
        }

        try (PreparedStatement del = conn.prepareStatement("DELETE FROM StockIngrediente WHERE armazem_id=?")) {
            del.setString(1, arm.getId());
            del.executeUpdate();
        }

        String sqlStock = "INSERT INTO StockIngrediente (armazem_id, ingrediente_id, quantidade) VALUES (?, ?, ?)";
        try (PreparedStatement pstm = conn.prepareStatement(sqlStock)) {
            for (Map.Entry<String, Integer> entry : arm.getInventario().entrySet()) {
                pstm.setString(1, arm.getId());
                pstm.setString(2, entry.getKey());
                pstm.setInt(3, entry.getValue());
                pstm.executeUpdate();
            }
        }
    }

    private void putPostos(Connection conn, String restId, List<PostoTrabalho> postos) throws SQLException {
        try (PreparedStatement del = conn.prepareStatement("DELETE FROM PostoTrabalho WHERE restaurante_id=?")) {
            del.setString(1, restId);
            del.executeUpdate();
        }
        String sql = "INSERT INTO PostoTrabalho (id, restaurante_id, funcionario_id, nome_posto) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstm = conn.prepareStatement(sql)) {
            for (PostoTrabalho pt : postos) {
                pstm.setString(1, pt.getId());
                pstm.setString(2, restId);
                pstm.setString(3, pt.getFuncionarioId());
                pstm.setString(4, pt.getNome());
                pstm.executeUpdate();
            }
        }
    }

    @Override
    public Restaurante remove(Object key) {
        Restaurante r = this.get(key);
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             PreparedStatement pstm = conn.prepareStatement("DELETE FROM restaurante WHERE id=?")) {
            pstm.setString(1, key.toString());
            pstm.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return r;
    }

    @Override
    public void putAll(Map<? extends String, ? extends Restaurante> m) {
        for (Restaurante r : m.values()) {
            this.put(r.getId(), r);
        }
    }

    @Override
    public void clear() {
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             Statement stm = conn.createStatement()) {
            stm.executeUpdate("TRUNCATE restaurante CASCADE");
        } catch (SQLException e) {
            // Database error!
            e.printStackTrace();
            throw new NullPointerException(e.getMessage());
        }
    }

    @Override
    public Set<String> keySet() {
        Set<String> keys = new HashSet<>();
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             Statement stm = conn.createStatement();
             ResultSet rs = stm.executeQuery("SELECT id FROM Restaurante")) {
            while (rs.next()) {
                keys.add(rs.getString("id"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return keys;
    }

    @Override
    public Collection<Restaurante> values() {
        Collection<Restaurante> res = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             Statement stm = conn.createStatement();
             ResultSet rs = stm.executeQuery("SELECT * FROM Restaurante")) {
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
    public Set<Entry<String, Restaurante>> entrySet() {
        Set<Entry<String, Restaurante>> entries = new HashSet<>();
        for (String id : this.keySet()) {
            Restaurante r = this.get(id);
            if (r != null) {
                entries.add(new AbstractMap.SimpleEntry<>(id, r));
            }
        }
        return entries;
    }

    public Map<String, Funcionario> getFuncionariosRestaurante (String restauranteId) {
        Map<String, Funcionario> res = new HashMap<>();
        String sql = "SELECT * FROM Funcionario WHERE restaurante_id=?";
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             PreparedStatement pstm = conn.prepareStatement(sql)) {
            pstm.setString(1, restauranteId);
            try (ResultSet rs = pstm.executeQuery()) {
                while (rs.next()) {
                    String funcionarioId = rs.getString("id");
                    Funcionario f = FuncionarioDAO.getInstance().get(funcionarioId);
                    if (f != null) {
                        res.put(funcionarioId, f);
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return res;
    }

    public List<PostoTrabalho> getPostosTrabalhoRestaurante (String restauranteId) {
        List<PostoTrabalho> list = new ArrayList<>();
        String sql = "SELECT * FROM PostoTrabalho WHERE restaurante_id = ?";

        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             PreparedStatement pstm = conn.prepareStatement(sql)) {
            pstm.setString(1, restauranteId);
            try (ResultSet rs = pstm.executeQuery()) {
                while (rs.next()) {
                    PostoTrabalho pt = new PostoTrabalho();
                    pt.setId(rs.getString("id"));
                    pt.setFuncionarioId(rs.getString("funcionario_id"));
                    pt.setNome(rs.getString("nome_posto"));
                    list.add(pt);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return list;
    }

    public void updateFuncionarioPostoTrabalho(String postoId, String funcionarioId) {
        String sql = "UPDATE PostoTrabalho SET funcionario_id = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             PreparedStatement pstm = conn.prepareStatement(sql)) {

            if (funcionarioId == null) {
                pstm.setNull(1, java.sql.Types.VARCHAR);
            } else {
                pstm.setString(1, funcionarioId);
            }

            pstm.setString(2, postoId);
            pstm.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
