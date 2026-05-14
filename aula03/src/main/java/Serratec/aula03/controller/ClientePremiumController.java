package Serratec.aula03.controller;


import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Serratec.aula03.classes.ClientePremium;
import Serratec.aula03.repository.ClientePremiumRepository;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/clientes-premium")
public class ClientePremiumController {

    private final ClientePremiumRepository repository;

    public ClientePremiumController(ClientePremiumRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ClientePremium salvar(@RequestBody @Valid ClientePremium cliente) {
        return repository.save(cliente);
    }

    @GetMapping
    public List<ClientePremium> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ClientePremium buscar(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow();
    }

    @PutMapping("/{id}")
    public ClientePremium atualizar(@PathVariable Long id,@Valid @RequestBody ClientePremium cliente) {

        cliente.setId(id);
        return repository.save(cliente);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}