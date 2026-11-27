package com.concessionaria.api_carros.controller;

import com.concessionaria.api_carros.model.Carro;
import com.concessionaria.api_carros.repository.CarroRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/carros")
public class CarroController {

    private final CarroRepository repository;

    public CarroController(CarroRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Carro> cadastrar(@RequestBody Carro carro) {
        Carro salvo = repository.save(carro);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @GetMapping
    public List<Carro> listarTodos() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Carro> buscarPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Carro> atualizar(@PathVariable Long id, @RequestBody Carro dadosAtualizados) {
        return repository.findById(id)
                .map(carroExistente -> {
                    carroExistente.setMarca(dadosAtualizados.getMarca());
                    carroExistente.setModelo(dadosAtualizados.getModelo());
                    carroExistente.setAnoFabricacao(dadosAtualizados.getAnoFabricacao());
                    carroExistente.setAnoModelo(dadosAtualizados.getAnoModelo());
                    carroExistente.setMotorizacao(dadosAtualizados.getMotorizacao());
                    Carro atualizado = repository.save(carroExistente);
                    return ResponseEntity.ok(atualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}