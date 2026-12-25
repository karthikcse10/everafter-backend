package com.everafter.backend.entity;

import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
public class CustomerBooking extends Base {
  @JsonIgnore public String customerEmail;
  @NotBlank public String couple;
  @NotBlank public String weddingDate;
  public String venue, packageName;
  public Integer guests;
  public BigDecimal amount;
}
