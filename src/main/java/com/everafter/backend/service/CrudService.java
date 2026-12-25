package com.everafter.backend.service;

import com.everafter.backend.entity.Base;

import java.util.*;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

public class CrudService<T extends Base> {
  private final JpaRepository<T, Long> repo;
  private final ObjectMapper mapper;
  CrudService(JpaRepository<T, Long> repo, ObjectMapper mapper) { this.repo = repo; this.mapper = mapper; }

  public List<T> all() { return repo.findAll(Sort.by("id")); }
  public T get(Long id) { return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Record not found")); }
  public T create(T item) { item.id = null; return repo.save(item); }
  public T update(Long id, Map<String, Object> changes) {
    changes.remove("id");
    return repo.save(mapper.updateValue(get(id), changes));
  }
  public void delete(Long id) { repo.delete(get(id)); }
}
