package com.everafter.backend.dto;

import com.everafter.backend.entity.CustomerBooking;

import java.util.*;

public record CustomerDto(String email, List<CustomerBooking> bookings) {}
