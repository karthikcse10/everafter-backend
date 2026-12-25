package com.everafter.backend.repository;

import com.everafter.backend.entity.CustomerBooking;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerBookingRepository extends JpaRepository<CustomerBooking, Long> {
  List<CustomerBooking> findByCustomerEmailOrderById(String email);
}
