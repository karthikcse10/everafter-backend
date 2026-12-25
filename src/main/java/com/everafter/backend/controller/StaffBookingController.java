package com.everafter.backend.controller;

import com.everafter.backend.entity.StaffBooking;
import com.everafter.backend.service.StaffBookingService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/staff-bookings")
public class StaffBookingController extends CrudController<StaffBooking> {
  StaffBookingController(StaffBookingService service) { super(service); }
}
