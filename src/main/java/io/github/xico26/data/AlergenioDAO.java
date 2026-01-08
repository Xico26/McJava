package io.github.xico26.data;

import io.github.xico26.sistemarestaurantes.ingredientes.Alergenio;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

public class AlergenioDAO implements Map<String, Alergenio> {
    private static AlergenioDAO singleton = null;

    public static AlergenioDAO getInstance() {
        if (AlergenioDAO.singleton == null) {
            AlergenioDAO.singleton = new AlergenioDAO();
        }
        return AlergenioDAO.singleton;
    }

    private AlergenioDAO() {

    }

    @Override
    public int size() {
        int i = 0;
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             Statement stm = conn.createStatement();
             ResultSet rs = stm.executeQuery("SELECT count(*) FROM Alergenio")) {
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
             PreparedStatement pstm = conn.prepareStatement("SELECT id FROM Alergenio WHERE id=?")) {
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
        Alergenio a = (Alergenio) value;
        return this.containsKey(a.getId());
    }

    @Override
    public Alergenio get(Object key) {
        Alergenio alergenio = null;
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             PreparedStatement pstm = conn.prepareStatement("SELECT * FROM Alergenio WHERE id=?")) {
            pstm.setString(1, key.toString());
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    String nome = rs.getString("nome");
                    alergenio = new Alergenio(nome);
                    alergenio.setId(rs.getString("id"));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return alergenio;
    }

    @Override
    public Alergenio put(String key, Alergenio value) {
        Alergenio res = this.get(key);
        String sql = "INSERT INTO Alergenio (id, nome) VALUES (?, ?) " +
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
    public Alergenio remove(Object key) {
        Alergenio i = this.get(key);
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             PreparedStatement pstm = conn.prepareStatement("DELETE FROM Alergenio WHERE id=?")) {
            pstm.setString(1, key.toString());
            pstm.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return i;
    }

    @Override
    public void putAll(Map<? extends String, ? extends Alergenio> m) {
        for (Alergenio alergenio : m.values()) {
            this.put(alergenio.getId(), alergenio);
        }
    }

    @Override
    public void clear() {
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             Statement stm = conn.createStatement()) {
            stm.executeUpdate("TRUNCATE Alergenio CASCADE");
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
    public Collection<Alergenio> values() {
        Collection<Alergenio> res = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             Statement stm = conn.createStatement();
             ResultSet rs = stm.executeQuery("SELECT * FROM Alergenio")) {
            while (rs.next()) {
                Alergenio i = new Alergenio(rs.getString("nome"));
                i.setId(rs.getString("id"));
                res.add(i);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return res;
    }

    @Override
    public Set<Entry<String, Alergenio>> entrySet() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
