package serratec.aula07.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import serratec.aula07.classes.Curso;
import serratec.aula07.classes.Topico;

public interface TopicoRepository extends JpaRepository<Topico, Long> {

    static List<Topico> findByCurso(Curso curso) {
        throw new UnsupportedOperationException("Unimplemented method 'findByCurso'");
    }

}
