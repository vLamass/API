package org.serratec.aula02.controlers;

import java.util.ArrayList;
import java.util.List;

import org.serratec.aula02.domain.Livro;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private static List<Livro> listaLivros = new ArrayList();

        static {
            listaLivros.add(new Livro(1L,"Harry Potter","Joanne Rowling"));
            listaLivros.add(new Livro(2L,"Percy Jackson","Rick Riordan" ));
            listaLivros.add(new Livro(3L,"The Witcher","Andrzej Sapkowski"));

        }

        @GetMapping
        public List<Livro>listaLivros(){
            return listaLivros;
        }

        @GetMapping("/{id}")
        public Livro buscaLivro(@PathVariable Long id){
            for(int f = 0; f<listaLivros.size(); f++){
                if(listaLivros.get(f).getId().equals(id)){
                    return listaLivros.get(f);
                }
            }
            return null;
        }

        @PostMapping
        @ResponseStatus(HttpStatus.CREATED)
        public Livro cadastraLivro(@RequestBody Livro livro){
            listaLivros.add(livro);
            return livro;
        }

        @PutMapping("/{id}")
        public Livro atualizaLivro(@RequestBody Livro livro, @PathVariable Long id){
            for(int f = 0; f<listaLivros.size(); f++){
                if(listaLivros.get(f).getId().equals(id)){
                    listaLivros.set(f, livro);
                    return livro;
                }
            }
            return null;
        }

        @DeleteMapping("/{id}")
        public void deletarLivro(@PathVariable Long id){
            for(int f = 0; f<listaLivros.size(); f++){
                if(listaLivros.get(f).getId().equals(id)){
                    listaLivros.remove(f);
                }
            }
        } 

        @GetMapping("/buscar")
        public List<Livro> buscaLivros(@RequestParam String autor){
            List<Livro> lista = new ArrayList<>();
            for(int f = 0; f<listaLivros.size(); f++){
                if(listaLivros.get(f).getAutor().equals(autor)){
                    lista.add(listaLivros.get(f));
                }
            }
            return null;
        }










}
