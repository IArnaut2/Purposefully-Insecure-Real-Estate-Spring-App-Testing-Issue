package com.example.realestate.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BuildingDTO {
    private String city;
    private String street;
    private int floorCount;
    private int elevator;
    private int parking;
    private int garage;
    private int cctv;
    private int intercom;

    public Map<String, Object> toMap() throws IllegalAccessException {
        Map<String, Object> map = new LinkedHashMap<>();

        for (Field field : this.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            map.put(field.getName(), field.get(this));
        } // [1]

        return map;
    }
}

// [1] https://www.baeldung.com/java-convert-object-to-map#using-reflection