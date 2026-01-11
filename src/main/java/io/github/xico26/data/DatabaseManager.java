package io.github.xico26.data;

import java.sql.*;

public class DatabaseManager {
    public static void initialize () {
        try (
                Connection conn = DriverManager.getConnection(DAOConfig.URL, DAOConfig.USERNAME, DAOConfig.PASSWORD);
                Statement stm = conn.createStatement()
        ) {
            // Funcionario
            stm.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS Funcionario (
                        id VARCHAR(50) NOT NULL PRIMARY KEY,
                        nome VARCHAR(100) NOT NULL,
                        contacto VARCHAR(20) NOT NULL,
                        username VARCHAR(100) UNIQUE NOT NULL,
                        password VARCHAR(100) NOT NULL,
                        cargo VARCHAR(30) NOT NULL,
                        CONSTRAINT chk_cargo CHECK (cargo IN (
                            'ADMINISTRADOR',
                            'GESTOR_RESTAURANTE',
                            'STAFF_RESTAURANTE'
                        ))
                    );""");
            // Alergenio
            stm.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS Alergenio (
                        id VARCHAR(50) NOT NULL PRIMARY KEY,
                        nome VARCHAR(100) NOT NULL UNIQUE
                    );""");
            // Ingrediente
            stm.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS Ingrediente (
                    id VARCHAR(50) NOT NULL PRIMARY KEY,
                    nome VARCHAR(100) NOT NULL UNIQUE
                    );""");
            // Produto
            stm.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS Produto (
                        id VARCHAR(50) NOT NULL PRIMARY KEY,
                        nome VARCHAR(100) NOT NULL,
                        preco DECIMAL(5, 2) NOT NULL,
                        peso INT NOT NULL,
                        tipo VARCHAR(20) NOT NULL DEFAULT 'PRODUTO',
                        CONSTRAINT chk_tipo CHECK (tipo IN (
                            'PRODUTO',
                            'MENU',
                            'BEBIDA'
                        ))
                    );""");
            // Menu
            stm.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS Produto_Menu (
                        menu_id VARCHAR(50),
                        produto_id VARCHAR(50),
                        PRIMARY KEY (menu_id, produto_id),
                        FOREIGN KEY (menu_id) REFERENCES Produto(id) ON DELETE CASCADE,
                        FOREIGN KEY (produto_id) REFERENCES Produto(id) ON DELETE CASCADE
                    );""");
            // AlergenioProduto
            stm.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS Alergenio_Produto (
                        produto_id VARCHAR(50),
                        alergenio_id VARCHAR(50),
                        PRIMARY KEY (produto_id, alergenio_id),
                        FOREIGN KEY (produto_id) REFERENCES Produto(id) ON DELETE CASCADE,
                        FOREIGN KEY (alergenio_id) REFERENCES Alergenio(id) ON DELETE CASCADE
                    );""");
            // IngredienteProduto
            stm.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS Ingrediente_Produto (
                        produto_id VARCHAR(50),
                        ingrediente_id VARCHAR(50),
                        quantidade INT NOT NULL,
                        PRIMARY KEY (produto_id, ingrediente_id),
                        FOREIGN KEY (produto_id) REFERENCES Produto(id) ON DELETE CASCADE,
                        FOREIGN KEY (ingrediente_id) REFERENCES Ingrediente(id) ON DELETE CASCADE
                    );""");
            // EstagioPreparacao
            stm.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS Estagio_Preparacao (
                        id VARCHAR(50) NOT NULL PRIMARY KEY,
                        produto_id VARCHAR(50),
                        nome VARCHAR(100),
                        posto_trabalho VARCHAR(50),
                        duracao_estimada INT,
                        ingrediente_id VARCHAR(50),
                        quantidade INT,
                        FOREIGN KEY (produto_id) REFERENCES Produto(id) ON DELETE CASCADE,
                        FOREIGN KEY (ingrediente_id) REFERENCES Ingrediente(id)
                    );""");
            // Pagamento
            stm.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS Pagamento (
                        id VARCHAR(50) NOT NULL PRIMARY KEY,
                        valor DECIMAL(5, 2) NOT NULL,
                        data_pagamento TIMESTAMP NOT NULL,
                        efetuado BOOLEAN DEFAULT FALSE,
                        metodo VARCHAR(20) NOT NULL,
                        CONSTRAINT chk_metodo CHECK (metodo IN ('DINHEIRO', 'MBWAY', 'CARTAO'))
                    );""");
            // Restaurante
            stm.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS Restaurante (
                        id VARCHAR(50) NOT NULL PRIMARY KEY,
                        localizacao VARCHAR(100),
                        gestor_id VARCHAR(50),
                        comunicados TEXT,
                        FOREIGN KEY (gestor_id) REFERENCES Funcionario(id)
                    );""");
            // Pedido
            stm.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS Pedido (
                        id VARCHAR(50) NOT NULL PRIMARY KEY,
                        tempo_efetivo INT,
                        nif_cliente VARCHAR(9),
                        notas_pedido TEXT,
                        data_pedido TIMESTAMP NOT NULL,
                        tipo_entrega VARCHAR(20) NOT NULL,
                        estado_pedido VARCHAR(20) NOT NULL,
                        pagamento_id VARCHAR(50),
                        restaurante_id VARCHAR(50),
                        CONSTRAINT chk_entrega CHECK (tipo_entrega IN ('LOCAL', 'TAKE_AWAY')),
                        CONSTRAINT chk_estado CHECK (estado_pedido IN ('EM_FILA', 'EM_PREPARACAO', 'PRONTO')),
                        FOREIGN KEY (pagamento_id) REFERENCES Pagamento(id) ON DELETE SET NULL,
                        FOREIGN KEY (restaurante_id) REFERENCES Restaurante(id) ON DELETE CASCADE
                    );""");
            // ProdutosPedido
            stm.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS Produtos_Pedido (
                        pedido_id VARCHAR(50),
                        produto_id VARCHAR(50),
                        quantidade INT NOT NULL DEFAULT 1,
                        PRIMARY KEY (pedido_id, produto_id),
                        FOREIGN KEY (pedido_id) REFERENCES Pedido(id) ON DELETE CASCADE,
                        FOREIGN KEY (produto_id) REFERENCES Produto(id)
                    );""");
            // PostoTrabalho
            stm.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS PostoTrabalho (
                        id VARCHAR(50) NOT NULL PRIMARY KEY,
                        restaurante_id VARCHAR(50),
                        funcionario_id VARCHAR(50),
                        nome_posto VARCHAR(50),
                        FOREIGN KEY (restaurante_id) REFERENCES Restaurante(id) ON DELETE CASCADE,
                        FOREIGN KEY (funcionario_id) REFERENCES Funcionario(id) ON DELETE SET NULL
                    );""");
            // Armazem
            stm.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS Armazem (
                        id VARCHAR(50) NOT NULL PRIMARY KEY,
                        restaurante_id VARCHAR(50) UNIQUE,
                        FOREIGN KEY (restaurante_id) REFERENCES Restaurante(id) ON DELETE CASCADE
                    );""");
            // StockIngrediente
            stm.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS StockIngrediente (
                        armazem_id VARCHAR(50) NOT NULL,
                        ingrediente_id VARCHAR(50) NOT NULL,
                        quantidade INT NOT NULL DEFAULT 0,
                        PRIMARY KEY (armazem_id, ingrediente_id),
                        FOREIGN KEY (armazem_id) REFERENCES Armazem(id) ON DELETE CASCADE,
                        FOREIGN KEY (ingrediente_id) REFERENCES Ingrediente(id)
                    );""");
            stm.executeUpdate("ALTER TABLE Funcionario ADD COLUMN IF NOT EXISTS restaurante_id VARCHAR(50) REFERENCES Restaurante(id)");

            String checkQuery = "SELECT COUNT(*) FROM Funcionario WHERE id = '0'";
            try (ResultSet rs = stm.executeQuery(checkQuery)) {
                if (rs.next() && rs.getInt(1) == 0) {
                    String query = "INSERT INTO Funcionario (id, nome, contacto, username, password, cargo, restaurante_id) VALUES (?, ?, ?, ?, ?, ?, ?)";
                    try (PreparedStatement pstmt = conn.prepareStatement(query)) {
                        pstmt.setString(1, "0");
                        pstmt.setString(2, "admin");
                        pstmt.setString(3, "200200200");
                        pstmt.setString(4, "admin");
                        pstmt.setString(5, "admin");
                        pstmt.setString(6, "ADMINISTRADOR");
                        pstmt.setNull(7, java.sql.Types.VARCHAR);
                        pstmt.executeUpdate();
                    }
                }
            }
        } catch (SQLException e) {
            // Erro a criar tabela...
            e.printStackTrace();
            throw new NullPointerException(e.getMessage());
        }
    }
}
