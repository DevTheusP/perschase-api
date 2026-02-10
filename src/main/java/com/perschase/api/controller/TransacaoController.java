package com.perschase.api.controller;

import com.perschase.api.model.Transacao;
import com.perschase.api.service.TransacaoService; // (1) Mudou o import!
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.util.UriComponentsBuilder;
import java.util.List;

@RestController
@RequestMapping("/transacoes")
public class TransacaoController {

    @Autowired
    private TransacaoService service; // Injetamos o Service, não o repository

    @GetMapping
    public ResponseEntity<List<Transacao>> listar() {
        var lista = service.listarTodas();
        return ResponseEntity.ok(lista); // Retorna 200 OK com a lista dentro
    }

    @PostMapping
    // Adiciona o 'UriComponentsBuilder' para gerar o endereço do novo recurso
    public ResponseEntity<Transacao> criar(@RequestBody @Valid Transacao transacao, UriComponentsBuilder uriBuilder) {
        var transacaoSalva = service.salvar(transacao);

        // Cria o endereço onde a transação pode ser encontrada (ex: localhost:8080/transacoes/5)
        var uri = uriBuilder.path("/transacoes/{id}").buildAndExpand(transacaoSalva.getId()).toUri();

        // Retorna 201 Created + Header com a URI + Corpo
        return ResponseEntity.created(uri).body(transacaoSalva);
    }
    @DeleteMapping("/{id}") // URL será: /transacoes/1
    public ResponseEntity<Void> deletar(@PathVariable Long id) { //  Pega o ID da URL
        service.deletar(id); // Manda o Service apagar
        return ResponseEntity.noContent().build(); // Retorna 204 (Deu certo, tchau)
    }
}