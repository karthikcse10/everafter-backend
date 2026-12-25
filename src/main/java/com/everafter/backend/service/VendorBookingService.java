package com.everafter.backend.service;

import com.everafter.backend.entity.VendorBooking;
import com.everafter.backend.repository.VendorBookingRepository;

import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
public class VendorBookingService extends CrudService<VendorBooking> {
  public VendorBookingService(VendorBookingRepository repo, ObjectMapper mapper) { super(repo, mapper); }
}
