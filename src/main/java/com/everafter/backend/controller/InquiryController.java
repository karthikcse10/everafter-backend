package com.everafter.backend.controller;

import com.everafter.backend.entity.Inquiry;
import com.everafter.backend.service.InquiryService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inquiries")
public class InquiryController extends CrudController<Inquiry> {
  InquiryController(InquiryService service) { super(service); }
}
