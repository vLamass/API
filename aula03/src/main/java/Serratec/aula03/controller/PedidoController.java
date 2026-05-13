package Serratec.aula03.controller;

import java.util.List;
import java.util.Optional;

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
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import Serratec.aula03.classes.Pedido;
import Serratec.aula03.repository.PedidoRepository;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

@Autowired
private PedidoRepository pedidoRepository;

@GetMapping
public List<Pedido> listarPedido(){
    return pedidoRepository.findAll();
}

@GetMapping("/{id}")
public ResponseEntity<Pedido> buscarPorId(@PathVariable Long id){
    Optional<Pedido> pedido = pedidoRepository.findById(id);

    if(pedido.isPresent()){
        return ResponseEntity.ok(pedido.get());
    }
    return ResponseEntity.notFound().build();
}

@PostMapping
@ResponseStatus(HttpStatus.CREATED)
public Pedido inserirPedido(@Valid @RequestBody Pedido pedido){
    return pedidoRepository.save(pedido);
}

@PutMapping("{id}")
public ResponseEntity<Pedido> atualizarPedido(@Valid @RequestBody Pedido pedido, @PathVariable Long id){
    if(!pedidoRepository.existsById(id)){
        return ResponseEntity.notFound().build();
    }
    pedido.setId(id);
    pedido = pedidoRepository.save(pedido);
    return ResponseEntity.ok(pedido);
}

@DeleteMapping("/{id}")
public ResponseEntity<Void> remover(@PathVariable Long id){
    if(!pedidoRepository.existsById(id)){
        return ResponseEntity.notFound().build();
    }
    pedidoRepository.deleteById(id);
    return ResponseEntity.noContent().build();
}


}
