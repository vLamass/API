package serratec.aula07.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import serratec.aula07.classes.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

}
