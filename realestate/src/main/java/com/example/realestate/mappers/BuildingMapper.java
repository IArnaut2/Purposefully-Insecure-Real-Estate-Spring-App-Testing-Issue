package com.example.realestate.mappers;

import com.example.realestate.dto.BuildingDTO;
import com.example.realestate.models.Building;

public class BuildingMapper {
    public static Building toEntity(BuildingDTO dto) {
        return Building.builder()
            .city(dto.getCity())
            .street(dto.getStreet())
            .floorCount(dto.getFloorCount())
            .elevator(dto.getElevator() > 0)
            .parking(dto.getParking() > 0)
            .garage(dto.getGarage() > 0)
            .cctv(dto.getCctv() > 0)
            .intercom(dto.getIntercom() > 0)
            .build();

    }

    public static BuildingDTO toDTO(Building entity) {
        return BuildingDTO.builder()
            .city(entity.getCity())
            .street(entity.getStreet())
            .floorCount(entity.getFloorCount())
            .elevator(entity.isElevator() ? 1 : 0)
            .parking(entity.isParking() ? 1 : 0)
            .garage(entity.isGarage() ? 1 : 0)
            .cctv(entity.isCctv() ? 1 : 0)
            .intercom(entity.isIntercom() ? 1 : 0)
            .build();
    }
}
