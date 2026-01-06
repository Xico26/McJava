package io.github.xico26.sistemarestaurantes.funcionarios;

import java.util.Map;

public class FuncionariosFacade implements IGestFuncionarios {
    private Map<String,Funcionario> funcionarios;

    @Override
    public Funcionario getFuncionario(String id) {
        return this.funcionarios.get(id);
    }
}
