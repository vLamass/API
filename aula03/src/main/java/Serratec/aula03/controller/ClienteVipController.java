package Serratec.aula03.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import Serratec.aula03.classes.ClienteVip;
import Serratec.aula03.exception.RecursoNaoEncontradoException;
import Serratec.aula03.repository.ClienteVipRepository;
import jakarta.validation.Valid;



@RestController
@RequestMapping("/clientes-vip")
public class ClienteVipController {

    private final ClienteVipRepository clienteVipRepository;

    public ClienteVipController(ClienteVipRepository clienteVipRepository) {
        this.clienteVipRepository = clienteVipRepository;
    }

    @GetMapping
    public List<ClienteVip> listarCliente() {
        return clienteVipRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteVip> buscarPorId(@PathVariable Long id) {

        ClienteVip cliente = clienteVipRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Cliente VIP " + id + " não encontrado"
                ));

        return ResponseEntity.ok(cliente);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClienteVip inserirCliente(@Valid @RequestBody ClienteVip cliente) {
        return clienteVipRepository.save(cliente);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteVip> atualizarCliente(
            @Valid @RequestBody ClienteVip cliente,
            @PathVariable Long id) {

        if (!clienteVipRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        cliente.setId(id);
        cliente = clienteVipRepository.save(cliente);

        return ResponseEntity.ok(cliente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {

        if (!clienteVipRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        clienteVipRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}