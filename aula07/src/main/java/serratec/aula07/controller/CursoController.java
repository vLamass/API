package serratec.aula07.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import serratec.aula07.classes.Aluno;
import serratec.aula07.classes.Curso;
import serratec.aula07.repository.AlunoRepository;
import serratec.aula07.repository.CursoRepository;
import serratec.aula07.repository.TopicoRepository;

@RestController
@RequestMapping("/cursos")
public class CursoController {

@Autowired
private CursoRepository cursoRepository;

@Autowired
private AlunoRepository alunoRepository;

@Autowired
private TopicoRepository topicoRepository;

@PostMapping
public Curso salvar(@RequestBody Curso curso) {

        if (curso.getAlunos() != null && !curso.getAlunos().isEmpty()) {

            List<Long> ids = curso.getAlunos()
                    .stream()
                    .map(Aluno::getId)
                    .toList();

            List<Aluno> alunos = alunoRepository.findAllById(ids);

            curso.setAlunos(alunos);
        }

        return cursoRepository.save(curso);
    }

@GetMapping
public List<Curso> listar() {
    return cursoRepository.findAll();
}

// @PostMapping("/{id}/topicos")
// public List<Topico> criarTopicoNoCurso(@PathVariable Long id, @RequestBody Topico topico) {
//      Curso curso = cursoRepository.findById(id)
//             .orElseThrow(() -> new RuntimeException("Curso não encontrado com id: " + id));
//              topico.setCurso(curso);
//              topicoRepository.save(topico);
//      return TopicoRepository.findByCurso(curso);
// }


}
