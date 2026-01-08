package io.github.xico26.data;

public class DAOConfig {
    static final String USERNAME = "postgres";
    static final String PASSWORD = "postgresroot";
    private static final String DATABASE = "McJava";
    private static final String DRIVER = "jdbc:postgresql";
    static final String URL = DRIVER+"://localhost:5432/" + DATABASE;
}
