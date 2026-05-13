package Serratec.aula03.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Serratec.aula03.classes.Cliente;


@Repository
public interface ClienteRepository extends JpaRepository<Cliente,Long>{

}
