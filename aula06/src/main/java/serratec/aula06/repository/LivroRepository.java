package serratec.aula06.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import serratec.aula06.classes.Livro;

public interface LivroRepository extends JpaRepository<Livro, Long>{

}
