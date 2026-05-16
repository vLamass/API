package serratec.aula07.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import serratec.aula07.classes.Curso;
import serratec.aula07.classes.Topico;
import serratec.aula07.repository.CursoRepository;
import serratec.aula07.repository.TopicoRepository;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

@Autowired
private TopicoRepository topicoRepository;

@Autowired
private CursoRepository cursoRepository;

@PostMapping
    public Topico criarTopico(@RequestBody Topico topico) {

    if (topico.getCurso() == null || topico.getCurso().getId() == null) {
        throw new RuntimeException("ID do curso é obrigatório.");
    }

        
    Curso curso = cursoRepository.findById(topico.getCurso().getId())
        .orElseThrow(() -> new RuntimeException("Curso não encontrado com id: " + topico.getCurso().getId()));

    topico.setCurso(curso);

        return topicoRepository.save(topico);
    }

@GetMapping
        public List<Topico> listarTopicos() {
            return topicoRepository.findAll();
    }

}
