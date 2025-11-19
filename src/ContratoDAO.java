package br.com.rpires.dao;

import br.com.rpires.model.Contrato;
import java.util.List;

public class ContratoDao implements IContratoDao {

    @Override
    public String salvar(Contrato contrato) {
        throw new UnsupportedOperationException("Operação não suportada no DAO real.");
    }

    @Override
    public Contrato buscar(Long id) {
        throw new UnsupportedOperationException("Operação não suportada no DAO real.");
    }

    @Override
    public List<Contrato> buscarTodos() {
        throw new UnsupportedOperationException("Operação não suportada no DAO real.");
    }

    @Override
    public String atualizar(Contrato contrato) {
        throw new UnsupportedOperationException("Operação não suportada no DAO real.");
    }

    @Override
    public boolean excluir(Long id) {
        throw new UnsupportedOperationException("Operação não suportada no DAO real.");
    }
}
