package com.example.coindesk.controller;

import com.example.coindesk.entity.Currency;
import com.example.coindesk.repository.CurrencyRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/currencies")
public class CurrencyController {

    private final CurrencyRepository repo;

    public CurrencyController(CurrencyRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Currency> list() {
        return repo.findAll();
    }

    @GetMapping("/{code}")
    public ResponseEntity<Currency> get(@PathVariable String code) {
        return repo.findById(code).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Currency create(@RequestBody Currency c) {
        return repo.save(c);
    }

    @PutMapping("/{code}")
    public ResponseEntity<Currency> update(@PathVariable String code, @RequestBody Currency c) {
        if (!repo.existsByCode(code)) return ResponseEntity.notFound().build();
        c.setCode(code);
        return ResponseEntity.ok(repo.save(c));
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<Void> delete(@PathVariable String code) {
        if (!repo.existsByCode(code)) return ResponseEntity.notFound().build();
        repo.deleteById(code);
        return ResponseEntity.noContent().build();
    }
}
