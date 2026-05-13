package Serratec.aula03.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Serratec.aula03.classes.Produto;


@Repository
public interface ProdutoRepository extends JpaRepository <Produto, Long>{
    
}




