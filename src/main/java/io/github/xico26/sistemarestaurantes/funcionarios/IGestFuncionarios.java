package io.github.xico26.sistemarestaurantes.funcionarios;

import java.util.List;

public interface IGestFuncionarios {
    Funcionario getFuncionario(String id);

    List<Funcionario> getFuncionariosByRestaurante(String id);

    List<String> getFuncionariosIdsByRestaurante(String restauranteId);

    void saveFuncionario(Funcionario f);

    Funcionario getFuncionarioByUsername(String username);

    String validaAcesso(String username, String password);
}
