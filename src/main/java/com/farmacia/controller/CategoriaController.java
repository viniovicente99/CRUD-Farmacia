package com.farmacia.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.farmacia.model.Categoria;
import com.farmacia.repository.CategoriaRepository;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/categories")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class CategoriaController {

	@Autowired
	private CategoriaRepository categoriaRepositorty;

	@GetMapping
	public ResponseEntity<List<Categoria>> getAll() {
		return ResponseEntity.ok(categoriaRepositorty.findAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Categoria> getById(@PathVariable Long id) {
		return categoriaRepositorty.findById(id).map(res -> ResponseEntity.ok(res))
				.orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
	}

	@GetMapping("/description/{description}")
	public ResponseEntity<List<Categoria>> getAllByDescription(@PathVariable String description) {
		return ResponseEntity.ok(categoriaRepositorty.findAllByDescriptionContainingIgnoreCase(description));
	}

	@PostMapping
	public ResponseEntity<Categoria> createCategory(@Valid @RequestBody Categoria categoria) {

		categoria.setId(null);

		return ResponseEntity.status(HttpStatus.CREATED).body(categoriaRepositorty.save(categoria));
	}

	@PutMapping
	public ResponseEntity<Categoria> editCategory(@Valid @RequestBody Categoria categoria) {
		return categoriaRepositorty.findById(categoria.getId())
				.map(res -> ResponseEntity.status(HttpStatus.CREATED).body(categoriaRepositorty.save(categoria)))
				.orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
	}

	@ResponseStatus(HttpStatus.NO_CONTENT)
	@DeleteMapping("/{id}")
	public void deleteCategory(@PathVariable Long id) {
		Optional<Categoria> categoria = categoriaRepositorty.findById(id);

		if (categoria.isEmpty())
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);

		categoriaRepositorty.deleteById(id);
	}

}
