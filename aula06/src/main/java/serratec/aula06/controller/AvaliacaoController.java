package serratec.aula06.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import serratec.aula06.classes.Avaliacao;
import serratec.aula06.classes.Livro;
import serratec.aula06.repository.AvaliacaoRepository;
import serratec.aula06.repository.LivroRepository;
import serratec.aula06.request.AvaliacaoRequest;

@RestController
@RequestMapping("/avaliacoes")
public class AvaliacaoController {

    @Autowired
    private AvaliacaoRepository avaliacaoRepository;

    @Autowired
    private LivroRepository livroRepository;

    @PostMapping
    public Avaliacao salvar(@RequestBody AvaliacaoRequest request) {

        Livro livro = livroRepository.findById(request.getIdLivro())
                .orElseThrow(() -> new RuntimeException("Livro não encontrado"));

        Avaliacao avaliacao = new Avaliacao();
        avaliacao.setComentario(request.getComentario());
        avaliacao.setNota(request.getNota());
        avaliacao.setDataAvaliacao(request.getDataAvaliacao());
        avaliacao.setLivro(livro);

        return avaliacaoRepository.save(avaliacao);
    }

    @GetMapping
    public List<Avaliacao> listar() {
        return avaliacaoRepository.findAll();
    }
}
