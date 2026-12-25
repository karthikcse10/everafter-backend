package com.everafter.backend.controller;

import com.everafter.backend.service.AccountService;
import com.everafter.backend.dto.LoginRequest;
import com.everafter.backend.entity.Staff;
import com.everafter.backend.entity.Vendor;

import jakarta.validation.Valid;
import java.util.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AccountController {
  private final AccountService s;
  AccountController(AccountService s) { this.s = s; }

  @GetMapping("/vendors") public List<Vendor> vendors() { return s.vendors(); }
  @GetMapping("/staff") public List<Staff> staff() { return s.staff(); }
  @PostMapping("/vendors") public Vendor register(@Valid @RequestBody Vendor v) { return s.register(v); }
  @PostMapping("/staff") public Staff register(@Valid @RequestBody Staff x) { return s.register(x); }
  @PostMapping("/vendors/login") public Vendor vendorLogin(@RequestBody LoginRequest l) { return s.vendorLogin(l); }
  @PostMapping("/staff/login") public Staff staffLogin(@RequestBody LoginRequest l) { return s.staffLogin(l); }
}
