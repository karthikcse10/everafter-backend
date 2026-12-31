package com.everafter.backend.service;

import com.everafter.backend.entity.Customer;
import com.everafter.backend.entity.CustomerBooking;
import com.everafter.backend.repository.CustomerBookingRepository;
import com.everafter.backend.dto.CustomerDto;
import com.everafter.backend.repository.CustomerRepository;

import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

@Service
public class CustomerService {
  private final CustomerRepository customers;
  private final CustomerBookingRepository bookings;
  private final ObjectMapper mapper;
  CustomerService(CustomerRepository c, CustomerBookingRepository b, ObjectMapper m) { customers = c; bookings = b; mapper = m; }

  public static String norm(String email) { return email == null ? "" : email.trim().toLowerCase(); }
  private CustomerDto dto(String email) { String n = norm(email); return new CustomerDto(n, bookings.findByCustomerEmailOrderById(n)); }

  public List<CustomerDto> all() { return customers.findAll().stream().map(c -> dto(c.email)).toList(); }
  public CustomerDto get(String email) {
    return customers.findByEmail(norm(email)).map(c -> dto(c.email))
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
  }
  public CustomerDto save(Customer input) {
    String email = norm(input.email);
    if (customers.findByEmail(email).isEmpty()) {
      var c = new Customer();
      c.email = email;
      customers.save(c);
    }
    return dto(email);
  }
  public CustomerDto add(String email, CustomerBooking b) {
    var c = new Customer();
    c.email = email;
    save(c);
    b.id = null;
    b.customerEmail = norm(email);
    bookings.save(b);
    return dto(b.customerEmail);
  }
  private CustomerBooking owned(String email, Long id) {
    return bookings.findById(id).filter(b -> norm(b.customerEmail).equals(norm(email)))
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found"));
  }
  public CustomerDto update(String email, Long id, Map<String, Object> changes) {
    changes.remove("id");
    bookings.save(mapper.updateValue(owned(email, id), changes));
    return dto(norm(email));
  }
  public CustomerDto delete(String email, Long id) {
    bookings.delete(owned(email, id));
    return dto(norm(email));
  }
}
