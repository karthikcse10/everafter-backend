package com.everafter.backend.service;

import com.everafter.backend.entity.StaffBooking;
import com.everafter.backend.repository.StaffBookingRepository;

import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
public class StaffBookingService extends CrudService<StaffBooking> {
  public StaffBookingService(StaffBookingRepository repo, ObjectMapper mapper) { super(repo, mapper); }
}
