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
                    String cargo = rs.getString("cargo");

                    f = new Funcionario(id, nome, contacto, cargo);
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
        Funcionario res = null;
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             Statement stm = conn.createStatement()) {

            // Inserir aluno
            stm.executeUpdate(
                    "INSERT INTO Funcionario VALUES ('"+value.getId()+"', '"+value.getNome()+"', '"+value.getContacto()+"', '"+value.getCargo()+"') " +
                            "ON CONFLICT (id) DO UPDATE SET nome=excluded.nome, contacto=excluded.contacto,  cargo=excluded.cargo);");

        } catch (SQLException e) {
            // Database error!
            e.printStackTrace();
            throw new NullPointerException(e.getMessage());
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
        throw new UnsupportedOperationException("Not supported yet.");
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
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
