package br.com.rpires.service;

import br.com.rpires.dao.IContratoDao;
import br.com.rpires.model.Contrato;
import java.util.List;

public class ContratoService implements IContratoService {

    private final IContratoDao dao;

    public ContratoService(IContratoDao dao) {
        this.dao = dao;
    }

    @Override
    public String salvar() {
        Contrato c = new Contrato(null, "Contrato de exemplo");
        return dao.salvar(c);
    }

    @Override
    public Contrato buscar(Long id) {
        return dao.buscar(id);
    }

    @Override
    public List<Contrato> buscarTodos() {
        return dao.buscarTodos();
    }

    @Override
    public String atualizar(Contrato contrato) {
        return dao.atualizar(contrato);
    }

    @Override
    public boolean excluir(Long id) {
        return dao.excluir(id);
    }
}
