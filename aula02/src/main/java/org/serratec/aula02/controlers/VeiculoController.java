package org.serratec.aula02.controlers;

import java.util.ArrayList;
import java.util.List;

import org.serratec.aula02.domain.Veiculo;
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
@RequestMapping("/veiculos")
public class VeiculoController {

    private static List<Veiculo> listaVeiculos = new ArrayList<>();

        static {
            listaVeiculos.add(new Veiculo(1L,"Fiat","Strada"));
            listaVeiculos.add(new Veiculo(2L,"Volkswagen","Golf"));
            listaVeiculos.add(new Veiculo(3L," Chevrolet", "Celta"));
            listaVeiculos.add(new Veiculo(1L,"Fiat","Argo"));
            listaVeiculos.add(new Veiculo(2L,"Volkswagen","Gol"));
            listaVeiculos.add(new Veiculo(3L," Chevrolet", "Astra"));
        }

    
        @GetMapping
        public List<Veiculo>listaVeiculos(){
            return listaVeiculos;
        }

        @GetMapping("/{id}")
        public Veiculo buscarVeiculo(@PathVariable Long id){
            for(int i = 0; i<listaVeiculos.size(); i++){
                if(listaVeiculos.get(i).getId().equals(id)){
                    return listaVeiculos.get(i);
                }
            }
        return null;
        }
        
        @PostMapping
        @ResponseStatus(HttpStatus.CREATED)
        public Veiculo cadastrarVeiculo(@RequestBody Veiculo veiculo){
            listaVeiculos.add(veiculo);
            return veiculo;
        }

        @PutMapping("/{id}")
        public Veiculo atualizarVeiculo(@RequestBody Veiculo veiculo, @PathVariable Long id){
            for(int i = 0; i<listaVeiculos.size(); i++){
                if(listaVeiculos.get(i).getId().equals(id)){
                    listaVeiculos.set(i,veiculo);
                    return veiculo;
                }
            }
            return null;
        }
        
        @DeleteMapping("/{id}")
        public void  deletarVeiculo(@PathVariable Long id){
            for(int i = 0; i<listaVeiculos.size(); i++){
                if(listaVeiculos.get(i).getId().equals(id)){
                    listaVeiculos.remove(i);
                }
            }
        }

        @GetMapping("/buscar")
        public List<Veiculo> buscarVeiculo(@RequestParam String marca){
            List<Veiculo> lista = new ArrayList<>();
            for(int i = 0; i<listaVeiculos.size(); i++){
                if(listaVeiculos.get(i).getMarca().equals(marca)){
                    lista.add(listaVeiculos.get(i));
                    
                }
            }
            return lista;
        }

        //http://localhost:8080/veiculo
        //http://localhost:8080/veiculo/2




}       
