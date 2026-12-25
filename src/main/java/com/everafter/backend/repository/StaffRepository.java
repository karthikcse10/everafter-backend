package com.everafter.backend.repository;

import com.everafter.backend.entity.Staff;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StaffRepository extends JpaRepository<Staff, Long> {
  Optional<Staff> findByEmail(String email);
}
