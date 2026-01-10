package io.github.xico26.data;

import io.github.xico26.sistemarestaurantes.funcionarios.Funcionario;

import java.sql.*;
import java.util.*;

public class FuncionarioDAO implements Map<String, Funcionario> {
    private static FuncionarioDAO singleton = null;

    public static FuncionarioDAO getInstance() {
        if (FuncionarioDAO.singleton == null) {
            FuncionarioDAO.singleton = new FuncionarioDAO();
        }
        return FuncionarioDAO.singleton;
    }

    private FuncionarioDAO () {

    }

    @Override
    public int size() {
        int i = 0;
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             Statement stm = conn.createStatement();
             ResultSet rs = stm.executeQuery("SELECT count(*) FROM Funcionario")) {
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
        boolean r;
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             PreparedStatement pstm = conn.prepareStatement("SELECT id FROM Funcionario WHERE id=?")) {
            pstm.setString(1, key.toString());
            try (ResultSet rs = pstm.executeQuery()) {
                r = rs.next();  // A chave existe na tabela
            }
        } catch (SQLException e) {
            // Database error!
            e.printStackTrace();
            throw new NullPointerException(e.getMessage());
        }
        return r;
    }

    @Override
    public boolean containsValue(Object value) {
        Funcionario f = (Funcionario) value;
        return this.containsKey(f.getId());
    }

    @Override
    public Funcionario get(Object key) {
        Funcionario f = null;
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             PreparedStatement pstm = conn.prepareStatement("SELECT * FROM Funcionario WHERE id=?")) {
            pstm.setString(1, key.toString());
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    String id = rs.getString("id");
                    String nome = rs.getString("nome");
                    String contacto = rs.getString("contacto");
                    String username = rs.getString("username");
                    String password = rs.getString("password");
                    String restauranteId = rs.getString("restaurante_id");
                    String cargo = rs.getString("cargo");

                    f = new Funcionario(id, nome, contacto, username, password, restauranteId, cargo);
                }
            }
        } catch (SQLException e) {
            // Database error!
            e.printStackTrace();
            throw new NullPointerException(e.getMessage());
        }
        return f;
    }

    @Override
    public Funcionario put(String key, Funcionario value) {
        Funcionario res = this.get(key);
        String sql = "INSERT INTO Funcionario (id, nome, contacto, username, password, cargo, restaurante_id) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?) " +
                "ON CONFLICT (id) DO UPDATE SET " +
                "nome = EXCLUDED.nome, " +
                "contacto = EXCLUDED.contacto, " +
                "username = EXCLUDED.username, " +
                "password = EXCLUDED.password, " +
                "cargo = EXCLUDED.cargo, " +
                "restaurante_id = EXCLUDED.restaurante_id";

        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             PreparedStatement pstm = conn.prepareStatement(sql)) {

            pstm.setString(1, value.getId());
            pstm.setString(2, value.getNome());
            pstm.setString(3, value.getContacto());
            pstm.setString(4, value.getUsername());
            pstm.setString(5, value.getPassword());
            pstm.setString(6, value.getCargo().toString());
            pstm.setString(7, value.getRestauranteId());

            pstm.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        return res;
    }

    @Override
    public Funcionario remove(Object key) {
        Funcionario f = this.get(key);
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             PreparedStatement a_pstm = conn.prepareStatement("DELETE FROM Funcionario WHERE id=?")) {
            a_pstm.setString(1, key.toString());
            a_pstm.executeUpdate();
        } catch (Exception e) {
            // Database error!
            e.printStackTrace();
            throw new NullPointerException(e.getMessage());
        }
        return f;
    }

    @Override
    public void putAll(Map<? extends String, ? extends Funcionario> m) {
        for(Funcionario f : m.values()) {
            this.put(f.getId(), f);
        }
    }

    @Override
    public void clear() {
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             Statement stm = conn.createStatement()) {
            stm.executeUpdate("TRUNCATE Funcionario CASCADE");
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
             ResultSet rs = stm.executeQuery("SELECT id FROM Funcionario")) {
            while (rs.next()) {
                keys.add(rs.getString("id"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return keys;
    }

    @Override
    public Collection<Funcionario> values() {
        Collection<Funcionario> res = new HashSet<>();
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             Statement stm = conn.createStatement();
             ResultSet rs = stm.executeQuery("SELECT id FROM Funcionario")) {
            while (rs.next()) {
                String id = rs.getString("id");
                Funcionario f = this.get(id);
                res.add(f);
            }
        } catch (Exception e) {
            // Database error!
            e.printStackTrace();
            throw new NullPointerException(e.getMessage());
        }
        return res;
    }

    @Override
    public Set<Entry<String, Funcionario>> entrySet() {
        Set<Entry<String, Funcionario>> entries = new HashSet<>();
        for (String key : this.keySet()) {
            entries.add(new AbstractMap.SimpleEntry<>(key, this.get(key)));
        }
        return entries;
    }

    public Funcionario getFuncionarioByUsername (String username) {
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             PreparedStatement pstm = conn.prepareStatement("SELECT id FROM Funcionario WHERE username = ?")) {
            pstm.setString(1, username);
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    return this.get(rs.getString("id"));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public List<Funcionario> getFuncionariosByRestaurante (String restauranteId) {
        List<Funcionario> res = new ArrayList<>();

        String sql = "SELECT id FROM Funcionario WHERE restaurante_id = ?";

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

    public List<String> getFuncionariosIdByRestaurante (String restauranteId) {
        List<String> res = new ArrayList<>();

        String sql = "SELECT id FROM Funcionario WHERE restaurante_id = ?";

        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             PreparedStatement pstm = conn.prepareStatement(sql)) {

            pstm.setString(1, restauranteId);

            try (ResultSet rs = pstm.executeQuery()) {
                while (rs.next()) {
                    res.add(rs.getString("id"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }

        return res;
    }
}
