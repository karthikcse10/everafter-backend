package com.everafter.backend.controller;

import com.everafter.backend.entity.VendorBooking;
import com.everafter.backend.service.VendorBookingService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vendor-bookings")
public class VendorBookingController extends CrudController<VendorBooking> {
  VendorBookingController(VendorBookingService service) { super(service); }
}
