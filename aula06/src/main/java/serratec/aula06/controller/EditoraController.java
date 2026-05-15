package serratec.aula06.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import serratec.aula06.classes.Editora;
import serratec.aula06.repository.EditoraRepository;



@RestController
@RequestMapping("/editoras")
public class EditoraController {


@Autowired
private EditoraRepository editoraRepository;

@PostMapping
public Editora salvar(@RequestBody Editora editora){
    return editoraRepository.save(editora);
}

@GetMapping
    public List<Editora> listar() {
        return editoraRepository.findAll();
    }

}
