package com.example.realestate.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ListingDTO {
    private String title;
    private int price;
    private LocalDate moveInDate;
    private boolean deposit;
    private boolean forStudents;
    private boolean forEmployed;
    private boolean smokingAllowed;
    private boolean petsAllowed;
}
