package com.everafter.backend.entity;

import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
public class Customer extends Base {
  @NotBlank @Email @Column(unique = true) public String email;
}
