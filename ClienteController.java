package br.ufal.loja.controller;

import br.ufal.loja.model.dominio.Cliente;
import br.ufal.loja.model.dominio.TipoCliente;
import br.ufal.loja.model.excecao.DadosInvalidosException;
import br.ufal.loja.model.excecao.LojaException;
import br.ufal.loja.model.persistencia.ClienteRepositorio;
import java.util.List;

public class ClienteController {
    private final ClienteRepositorio repositorio;

    public ClienteController(ClienteRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public Cliente cadastrar(String cpf, String nome, TipoCliente tipo) throws LojaException {
        Cliente cliente = new Cliente(cpf, nome, tipo);
        if (repositorio.existe(cliente.getCpf())) {
            throw new DadosInvalidosException("Já existe cliente com este CPF");
        }
        repositorio.salvar(cliente);
        return cliente;
    }

    public List<Cliente> listar() {
        return repositorio.listar();
    }

    public Cliente buscar(String cpf) throws LojaException {
        return repositorio.obterPorId(cpf.replaceAll("\\D", ""));
    }

    public void alterar(String cpf, String novoNome, TipoCliente novoTipo) throws LojaException {
        Cliente c = buscar(cpf);
        c.setNome(novoNome);
        c.setTipo(novoTipo);
        repositorio.salvar(c);
    }

    public void remover(String cpf) throws LojaException {
        repositorio.remover(cpf.replaceAll("\\D", ""));
    }
}
