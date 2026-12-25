package com.everafter.backend.repository;

import com.everafter.backend.entity.Vendor;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendorRepository extends JpaRepository<Vendor, Long> {
  Optional<Vendor> findByEmail(String email);
  Optional<Vendor> findByVendorId(String vendorId);
}
