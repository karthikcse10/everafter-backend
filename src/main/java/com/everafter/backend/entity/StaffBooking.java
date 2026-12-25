package com.everafter.backend.entity;

import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
public class StaffBooking extends Base {
  public String staffName, staffEmail, workType, location, shiftTime, status;
  public BigDecimal amount;
  @Column(length = 2000) public String description;
  @PrePersist void defaults() { if (status == null) status = "Booking received"; }
}
