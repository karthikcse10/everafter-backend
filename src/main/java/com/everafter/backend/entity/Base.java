package com.everafter.backend.entity;

import jakarta.persistence.*;

@MappedSuperclass
public abstract class Base {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) public Long id;
}
