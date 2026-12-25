package com.everafter.backend.controller;

import com.everafter.backend.entity.Base;
import com.everafter.backend.service.CrudService;

import jakarta.validation.Valid;
import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

public abstract class CrudController<T extends Base> {
  private final CrudService<T> service;
  CrudController(CrudService<T> service) { this.service = service; }

  @GetMapping public List<T> all() { return service.all(); }
  @GetMapping("/{id}") public T get(@PathVariable Long id) { return service.get(id); }
  @PostMapping @ResponseStatus(HttpStatus.CREATED) public T create(@Valid @RequestBody T item) { return service.create(item); }
  @PutMapping("/{id}") public T update(@PathVariable Long id, @RequestBody Map<String, Object> changes) { return service.update(id, changes); }
  @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id) { service.delete(id); }
}
