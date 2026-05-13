package org.serratec.aula02.controlers;

import java.util.ArrayList;
import java.util.List;

import org.serratec.aula02.domain.aluno;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/alunos")
@RestController
public class alunoController {

    private static List<aluno> listaAlunos = new ArrayList<>();

        static {
		listaAlunos.add(new aluno(2354L, "Carla", "2224-0439"));
		listaAlunos.add(new aluno(2343L, "Carlos", "2334-0239"));
		listaAlunos.add(new aluno(1409L, "Maria", "2343-2345"));
	}

    @GetMapping
    public List<aluno>listaAlunos(){
        return listaAlunos;
    }

    @GetMapping("/{matricula}")
    public aluno buscarAlunoPorMatricula(@PathVariable Long matricula){
        for(int i = 0; i<listaAlunos.size();i++){
            if(listaAlunos.get(i).getMatricula().equals(matricula)){
                return listaAlunos.get(i);
            }
        }
        return null;   
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public aluno cadastrarAluno(@RequestBody aluno aluno){
        listaAlunos.add(aluno);
        return aluno;
    }

    @DeleteMapping("/{matricula}")
        public void deletarAluno(@PathVariable Long matricula){
            for(int i = 0; i<listaAlunos.size(); i++){
                if(listaAlunos.get(i).getMatricula().equals(matricula)){
                    listaAlunos.remove(i);
                }
            }
        }

       @PutMapping("/{matricula}")
	public aluno atualizarAluno (@RequestBody aluno aluno, @PathVariable Long matricula) {
		for (int i = 0; i<listaAlunos.size(); i++) {
			if (listaAlunos.get(i).getMatricula().equals(matricula)) {
				listaAlunos.set(i, aluno);
				return aluno;

            }
    }
        return null;
}
}   