package com.everafter.backend.entity;

import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
public class Inquiry extends Base {
  @NotBlank public String name;
  @NotBlank @Email public String email;
  public String phone, date, guests, packageId, subject;
  @Column(length = 2000) public String message;
  public String createdAt;
  @PrePersist void stamp() { createdAt = java.time.Instant.now().toString(); }
}
