package io.github.xico26.sistemarestaurantes.funcionarios;

import io.github.xico26.data.FuncionarioDAO;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FuncionariosFacade implements IGestFuncionarios {
    private final Map<String,Funcionario> funcionarios;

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

    @Override
    public List<Funcionario> getFuncionariosByRestaurante(String id) {
        return new ArrayList<>(((FuncionarioDAO)this.funcionarios).getFuncionariosByRestaurante(id));
    }

    @Override
    public List<String> getFuncionariosIdsByRestaurante(String restauranteId) {
        return new ArrayList<>(((FuncionarioDAO)this.funcionarios).getFuncionariosIdByRestaurante(restauranteId));
    }

    @Override
    public void saveFuncionario(Funcionario f) {
        this.funcionarios.put(f.getId(), f);
    }

    @Override
    public Funcionario getFuncionarioByUsername(String username) {
        return ((FuncionarioDAO) (this.funcionarios)).getFuncionarioByUsername(username);
    }

    @Override
    public String validaAcesso(String username, String password) {
        Funcionario f = getFuncionarioByUsername(username);

        if (f == null) {
            return null;
        }

        if (!f.getPassword().equals(password)) {
            return null;
        }

        return f.getId();
    }
}
