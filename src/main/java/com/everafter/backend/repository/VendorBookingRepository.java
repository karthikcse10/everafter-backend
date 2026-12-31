package com.everafter.backend.repository;

import com.everafter.backend.entity.VendorBooking;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendorBookingRepository extends JpaRepository<VendorBooking, Long> {
  List<VendorBooking> findByBookedByVendorIdIgnoreCase(String bookedByVendorId);
}
