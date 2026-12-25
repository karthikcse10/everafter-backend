package com.everafter.backend.controller;

import com.everafter.backend.entity.Customer;
import com.everafter.backend.entity.CustomerBooking;
import com.everafter.backend.dto.CustomerDto;
import com.everafter.backend.service.CustomerService;

import jakarta.validation.Valid;
import java.util.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
  private final CustomerService s;
  CustomerController(CustomerService s) { this.s = s; }

  @GetMapping public List<CustomerDto> all() { return s.all(); }
  @GetMapping("/{email}") public CustomerDto get(@PathVariable String email) { return s.get(email); }
  @PostMapping public CustomerDto save(@Valid @RequestBody Customer c) { return s.save(c); }
  @PostMapping("/{email}/bookings") public CustomerDto add(@PathVariable String email, @Valid @RequestBody CustomerBooking b) { return s.add(email, b); }
  @PutMapping("/{email}/bookings/{id}") public CustomerDto update(@PathVariable String email, @PathVariable Long id, @RequestBody Map<String, Object> changes) { return s.update(email, id, changes); }
  @DeleteMapping("/{email}/bookings/{id}") public CustomerDto delete(@PathVariable String email, @PathVariable Long id) { return s.delete(email, id); }
}
