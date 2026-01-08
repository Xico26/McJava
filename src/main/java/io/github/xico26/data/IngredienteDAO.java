package io.github.xico26.data;

import io.github.xico26.sistemarestaurantes.ingredientes.Ingrediente;

import java.sql.*;
import java.util.*;

public class IngredienteDAO implements Map<String, Ingrediente> {
    private static IngredienteDAO singleton = null;

    public static IngredienteDAO getInstance() {
        if (IngredienteDAO.singleton == null) {
            IngredienteDAO.singleton = new IngredienteDAO();
        }
        return IngredienteDAO.singleton;
    }

    private IngredienteDAO () {

    }

    @Override
    public int size() {
        int i = 0;
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             Statement stm = conn.createStatement();
             ResultSet rs = stm.executeQuery("SELECT count(*) FROM Ingrediente");) {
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
             PreparedStatement pstm = conn.prepareStatement("SELECT id FROM Ingrediente WHERE id=?")) {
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
        Ingrediente i = (Ingrediente) value;
        return this.containsKey(i.getId());
    }

    @Override
    public Ingrediente get(Object key) {
        Ingrediente ingrediente = null;
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             PreparedStatement pstm = conn.prepareStatement("SELECT * FROM Ingrediente WHERE id=?")) {
            pstm.setString(1, key.toString());
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    String nome = rs.getString("nome");
                    ingrediente = new Ingrediente(nome);
                    ingrediente.setId(rs.getString("id"));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return ingrediente;
    }

    @Override
    public Ingrediente put(String key, Ingrediente value) {
        Ingrediente res = this.get(key);
        String sql = "INSERT INTO Ingrediente (id, nome) VALUES (?, ?) " +
                "ON CONFLICT (id) DO UPDATE SET nome = EXCLUDED.nome";

        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             PreparedStatement pstm = conn.prepareStatement(sql)) {
            pstm.setString(1, value.getId());
            pstm.setString(2, value.getNome());
            pstm.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return res;
    }

    @Override
    public Ingrediente remove(Object key) {
        Ingrediente i = this.get(key);
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             PreparedStatement pstm = conn.prepareStatement("DELETE FROM Ingrediente WHERE id=?")) {
            pstm.setString(1, key.toString());
            pstm.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return i;
    }

    @Override
    public void putAll(Map<? extends String, ? extends Ingrediente> m) {
        for (Ingrediente ingrediente : m.values()) {
            this.put(ingrediente.getId(), ingrediente);
        }
    }

    @Override
    public void clear() {
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             Statement stm = conn.createStatement()) {
            stm.executeUpdate("TRUNCATE Ingrediente CASCADE");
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
    public Collection<Ingrediente> values() {
        Collection<Ingrediente> res = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             Statement stm = conn.createStatement();
             ResultSet rs = stm.executeQuery("SELECT * FROM Ingrediente")) {
            while (rs.next()) {
                Ingrediente i = new Ingrediente(rs.getString("nome"));
                i.setId(rs.getString("id"));
                res.add(i);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return res;
    }

    @Override
    public Set<Entry<String, Ingrediente>> entrySet() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
