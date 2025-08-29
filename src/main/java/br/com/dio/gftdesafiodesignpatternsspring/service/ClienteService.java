package br.com.dio.gftdesafiodesignpatternsspring.service;

import br.com.dio.gftdesafiodesignpatternsspring.model.Cliente;

public interface ClienteService {

    Iterable<Cliente> buscarTodos();

    Cliente buscarPorId(Long id);

    void inserir(Cliente cliente);

    void atualizar(Long id, Cliente cliente);

    void deletar(Long id);
}
