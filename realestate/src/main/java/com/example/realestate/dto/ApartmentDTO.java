package com.example.realestate.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApartmentDTO {
    private int unit;
    private int roomCount;
    private int area;
    private int floor;
    private String condition;
    private String heating;
    private String furnished;
    private boolean ac;
    private boolean phone;
    private boolean television;
    private boolean internet;
}
