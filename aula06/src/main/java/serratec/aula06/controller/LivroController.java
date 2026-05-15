package serratec.aula06.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import serratec.aula06.classes.Editora;
import serratec.aula06.classes.Livro;
import serratec.aula06.repository.EditoraRepository;
import serratec.aula06.repository.LivroRepository;
import serratec.aula06.request.LivroRequest;


@RestController
@RequestMapping("/livros")
public class LivroController {

@Autowired 
private LivroRepository livroRepository;

@Autowired
private EditoraRepository editoraRepository;


@PostMapping
    public Livro salvar(@RequestBody LivroRequest request) {

        Editora editora = editoraRepository.findById(request.getIdEditora())
                .orElseThrow(() -> new RuntimeException("Editora não encontrada"));

        Livro livro = new Livro();

        livro.setTitulo(request.getTitulo());
        livro.setIsbn(request.getIsbn());
        livro.setAnoPublicacao(request.getAnoPublicacao());
        livro.setPreco(request.getPreco());
        livro.setEditora(editora);

        return livroRepository.save(livro);
    }

@GetMapping
    public List<Livro> listar() {
        return livroRepository.findAll();
    }
}
