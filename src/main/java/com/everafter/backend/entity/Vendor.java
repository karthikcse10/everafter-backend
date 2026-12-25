package com.everafter.backend.entity;

import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
public class Vendor extends Base {
  public String vendorId, ownerName, phone, category, city;
  @NotBlank public String businessName;
  @NotBlank @Email @Column(unique = true) public String email;
  @JsonProperty(access = JsonProperty.Access.WRITE_ONLY) public String password;
}
