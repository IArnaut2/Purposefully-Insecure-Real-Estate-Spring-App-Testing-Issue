package com.example.realestate.services;

import com.example.realestate.dto.BuildingDTO;
import com.example.realestate.models.Building;

public interface BuildingService {
    Building findOrCreate(BuildingDTO dto) throws IllegalAccessException;

    void update(Building building, BuildingDTO dto) throws IllegalAccessException;

    void delete(Building building);
}
