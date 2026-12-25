package com.everafter.backend.entity;

import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
public class Staff extends Base {
  @NotBlank public String name;
  @NotBlank @Email @Column(unique = true) public String email;
  @JsonProperty(access = JsonProperty.Access.WRITE_ONLY) public String password;
}
