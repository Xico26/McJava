package io.github.xico26.data;

import io.github.xico26.sistemarestaurantes.ingredientes.Ingrediente;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class IngredienteDAO implements Map<String, Ingrediente> {
    private static IngredienteDAO singleton = null;

    public static IngredienteDAO getInstance() {
        if (IngredienteDAO.singleton == null) {
            IngredienteDAO.singleton = new IngredienteDAO();
        }
        return IngredienteDAO.singleton;
    }

    private IngredienteDAO () {
        try (Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
             Statement stm = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS salas (" +
                    "Num varchar(10) NOT NULL PRIMARY KEY," +
                    "Edificio varchar(45) DEFAULT NULL," +
                    "Capacidade int(4) DEFAULT 0)";
            stm.executeUpdate(sql);
            sql = "CREATE TABLE IF NOT EXISTS turmas (" +
                    "Id varchar(10) NOT NULL PRIMARY KEY," +
                    "Sala varchar(10) DEFAULT NULL," +
                    "foreign key(Sala) references salas(Num))";
            stm.executeUpdate(sql);
            sql = "CREATE TABLE IF NOT EXISTS alunos (" +
                    "Num varchar(10) NOT NULL PRIMARY KEY," +
                    "Nome varchar(45) DEFAULT NULL," +
                    "Email varchar(45) DEFAULT NULL," +
                    "Turma varchar(10), foreign key(Turma) references turmas(Id))";
            stm.executeUpdate(sql);
        } catch (SQLException e) {
            // Erro a criar tabela...
            e.printStackTrace();
            throw new NullPointerException(e.getMessage());
        }
    }

    @Override
    public int size() {
        return 0;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public boolean containsKey(Object key) {
        return false;
    }

    @Override
    public boolean containsValue(Object value) {
        return false;
    }

    @Override
    public Ingrediente get(Object key) {
        return null;
    }

    @Override
    public Ingrediente put(String key, Ingrediente value) {
        return null;
    }

    @Override
    public Ingrediente remove(Object key) {
        return null;
    }

    @Override
    public void putAll(Map<? extends String, ? extends Ingrediente> m) {

    }

    @Override
    public void clear() {

    }

    @Override
    public Set<String> keySet() {
        return Set.of();
    }

    @Override
    public Collection<Ingrediente> values() {
        return List.of();
    }

    @Override
    public Set<Entry<String, Ingrediente>> entrySet() {
        return Set.of();
    }
}
