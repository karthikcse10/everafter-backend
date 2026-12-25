package com.everafter.backend.controller;

import com.everafter.backend.dto.LoginRequest;
import com.everafter.backend.entity.StaffBooking;
import com.everafter.backend.service.*;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
  private final AccountService accounts;
  private final CustomerService customers;
  private final VendorBookingService vendorBookings;
  private final StaffBookingService staffBookings;

  AdminController(AccountService a, CustomerService c, VendorBookingService v, StaffBookingService s) {
    accounts = a; customers = c; vendorBookings = v; staffBookings = s;
  }

  @PostMapping("/login")
  public Map<String, String> login(@RequestBody LoginRequest request) {
    accounts.adminLogin(request);
    return Map.of("message", "Login successful", "role", "admin");
  }

  @GetMapping("/bookings")
  public Map<String, Object> bookings() {
    return Map.of("customers", customers.all(), "vendorBookings", vendorBookings.all(), "staffBookings", staffBookings.all());
  }

  @PostMapping("/bookings")
  @ResponseStatus(HttpStatus.CREATED)
  public StaffBooking book(@Valid @RequestBody StaffBooking booking) {
    return staffBookings.create(booking);
  }
}
