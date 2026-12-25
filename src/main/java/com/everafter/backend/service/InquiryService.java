package com.everafter.backend.service;

import com.everafter.backend.entity.Inquiry;
import com.everafter.backend.repository.InquiryRepository;

import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
public class InquiryService extends CrudService<Inquiry> {
  public InquiryService(InquiryRepository repo, ObjectMapper mapper) { super(repo, mapper); }
}
