package com.everafter.backend.entity;

import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
public class VendorBooking extends Base {
  public String vendorId, vendorName, vendorCategory, coupleName, eventDate, eventTime, location;
  public String customerEmail, bookingType, bookedByVendorId, bookedByVendorName, status;
  @Column(length = 2000) public String requirements;
  public Integer guests;
  public BigDecimal amount, vendorAmount;
  @PrePersist void defaults() {
    if (status == null) status = "Request received";
    if (bookingType == null) bookingType = bookedByVendorId == null ? "customer" : "vendor";
    customerEmail = customerEmail == null ? "" : customerEmail.trim().toLowerCase();
  }
}
