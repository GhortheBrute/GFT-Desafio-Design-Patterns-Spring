package br.com.dio.gftdesafiodesignpatternsspring.repository;

import br.com.dio.gftdesafiodesignpatternsspring.model.Cliente;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends CrudRepository<Cliente, Long> {

}
