package io.github.xico26.sistemarestaurantes.funcionarios;

import io.github.xico26.data.FuncionarioDAO;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FuncionariosFacade implements IGestFuncionarios {
    private Map<String,Funcionario> funcionarios;

    public FuncionariosFacade() {
        this.funcionarios = FuncionarioDAO.getInstance();
    }

    @Override
    public Funcionario getFuncionario(String id) {
        return this.funcionarios.get(id);
    }

    public List<Funcionario> getFuncionarios() {
        return new ArrayList<>(this.funcionarios.values());
    }
}
