package br.com.dio.gftdesafiodesignpatternsspring.repository;

import br.com.dio.gftdesafiodesignpatternsspring.model.Endereco;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnderecoRepository extends CrudRepository<Endereco, String> {

    Endereco cep(String cep);
}
