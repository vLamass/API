package Serratec.aula03.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

import Serratec.aula03.classes.Cliente;
import Serratec.aula03.exception.RecursoNaoEncontradoException;
import Serratec.aula03.repository.ClienteRepository;
import jakarta.validation.Valid;


@RestController
@RequestMapping("/clientes")
public class ClienteController {

@Autowired
private ClienteRepository clienteRepository;

@GetMapping
public List<Cliente> listarCliente(){
    return clienteRepository.findAll();
}

@GetMapping("/{id}")
public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id){
        Cliente cliente = clienteRepository.findById(id)

        .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente " + id + " não encontrado"));
        return ResponseEntity.ok(cliente);
    }
    

@PostMapping
@ResponseStatus(HttpStatus.CREATED)
public Cliente inserirCliente(@Valid @RequestBody Cliente cliente){
    return clienteRepository.save(cliente);
}

@PutMapping("/{id}")
public ResponseEntity<Cliente> atualizarCliente(@Valid @RequestBody Cliente cliente, @PathVariable Long id){
    if(!clienteRepository.existsById(id)){
        return ResponseEntity.notFound().build();
    }
    cliente.setId(id);
    cliente = clienteRepository.save(cliente);
    return ResponseEntity.ok(cliente);
}

@DeleteMapping("/{id}")
public ResponseEntity <Void> remover(@PathVariable Long id){
    if(!clienteRepository.existsById(id)){
        return ResponseEntity.notFound().build();
    }
    clienteRepository.deleteById(id);
    return ResponseEntity.noContent().build();
}

@GetMapping("/{buscar}")
public List<Cliente> buscarPorNome(@RequestParam String nome){
    return clienteRepository.findAll()//lista todos os nomes
            .stream()
            .filter(c -> c.getNome()//aplica o filtro desejado
            .toLowerCase()//se for maiusculo ou minisculo 
            .contains(nome.toLowerCase()))//se tiver joga na lista abaixo
            .collect(Collectors.toList());//junta e passa toda lista filtrada 
        
    








}
}
