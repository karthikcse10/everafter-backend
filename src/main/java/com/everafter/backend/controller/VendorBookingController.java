package com.everafter.backend.controller;

import com.everafter.backend.entity.VendorBooking;
import com.everafter.backend.repository.VendorBookingRepository;
import com.everafter.backend.service.VendorBookingService;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vendor-bookings")
public class VendorBookingController extends CrudController<VendorBooking> {
  private final VendorBookingRepository vendorBookingRepository;

  VendorBookingController(VendorBookingService service, VendorBookingRepository vendorBookingRepository) {
    super(service);
    this.vendorBookingRepository = vendorBookingRepository;
  }

  @GetMapping(params = "vendorId")
  public List<VendorBooking> listByVendor(@RequestParam String vendorId) {
    return vendorBookingRepository.findByBookedByVendorIdIgnoreCase(vendorId.trim());
  }
}
