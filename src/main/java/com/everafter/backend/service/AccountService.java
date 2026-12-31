package com.everafter.backend.service;

import com.everafter.backend.dto.LoginRequest;
import com.everafter.backend.entity.Staff;
import com.everafter.backend.repository.StaffRepository;
import com.everafter.backend.entity.Vendor;
import com.everafter.backend.repository.VendorRepository;

import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AccountService {
  private final VendorRepository vendors;
  private final StaffRepository staff;
  private final PasswordEncoder encoder;
  @Value("${app.admin.username}") private String adminUser;
  @Value("${app.admin.password}") private String adminPassword;
  AccountService(VendorRepository v, StaffRepository s, PasswordEncoder e) { vendors = v; staff = s; encoder = e; }

  public List<Vendor> vendors() { return vendors.findAll(); }
  public List<Staff> staff() { return staff.findAll(); }

  public Vendor register(Vendor v) {
    v.id = null;
    v.email = CustomerService.norm(v.email);
    if (vendors.findByEmail(v.email).isPresent()) throw taken();
    v.password = hash(v.password);
    vendors.save(v);
    v.vendorId = "VND-" + (1000 + v.id);
    return vendors.save(v);
  }

  public Staff register(Staff s) {
    s.id = null;
    s.email = CustomerService.norm(s.email);
    if (staff.findByEmail(s.email).isPresent()) throw taken();
    s.password = hash(s.password);
    return staff.save(s);
  }

  public Vendor vendorLogin(LoginRequest l) {
    String id = CustomerService.norm(l.identifier());
    return vendors.findByEmail(id).or(() -> vendors.findByVendorId(id.toUpperCase()))
        .filter(v -> encoder.matches(l.password(), v.password)).orElseThrow(this::bad);
  }

  public Staff staffLogin(LoginRequest l) {
    return staff.findByEmail(CustomerService.norm(l.identifier()))
        .filter(s -> encoder.matches(l.password(), s.password)).orElseThrow(this::bad);
  }

  public void adminLogin(LoginRequest l) {
    if (!adminUser.equals(l.identifier()) || !adminPassword.equals(l.password())) throw bad();
  }

  private String hash(String p) {
    if (p == null || p.isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Password required");
    return encoder.encode(p);
  }
  private ResponseStatusException taken() { return new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered"); }
  private ResponseStatusException bad() { return new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid login"); }

  public Staff getStaff(Long id) {
    return staff.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Staff not found"));
  }

  public Staff updateStaff(Long id, Staff body) {
    Staff existing = getStaff(id);
    if (body.name != null) existing.name = body.name;
    if (body.email != null) existing.email = CustomerService.norm(body.email);
    if (body.password != null && !body.password.isBlank()) {
      existing.password = hash(body.password);
    }
    return staff.save(existing);
  }

  public void deleteStaff(Long id) {
    Staff existing = getStaff(id);
    staff.delete(existing);
  }
}
