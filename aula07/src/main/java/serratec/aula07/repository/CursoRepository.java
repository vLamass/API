package serratec.aula07.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import serratec.aula07.classes.Curso;

public interface CursoRepository extends JpaRepository<Curso, Long>{

}
