package com.everafter.backend.repository;

import com.everafter.backend.entity.Inquiry;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InquiryRepository extends JpaRepository<Inquiry, Long> {

}
