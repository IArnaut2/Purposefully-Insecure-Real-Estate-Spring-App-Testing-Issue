package com.example.realestate.services.impl;

import com.example.realestate.dto.BuildingDTO;
import com.example.realestate.models.Building;
import com.example.realestate.services.BuildingService;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
public class BuildingServiceImpl implements BuildingService {
    @Autowired
    private EntityManager manager;
    @Autowired
    private StatementHelper helper;

    @Transactional
    @Override
    public Building findOrCreate(BuildingDTO dto) throws IllegalAccessException {
        String sql = "SELECT * FROM buildings WHERE city ILIKE '" + dto.getCity() + "' AND street ILIKE '" + dto.getStreet() + "'";
        Building building = (Building) manager.createNativeQuery(sql, Building.class).getSingleResultOrNull();
        System.out.println(sql);
        System.out.println(building);

        if (building == null) {
             Map<String, Object> map = dto.toMap();

             sql = helper.insertSQL("buildings", map);
             manager.createNativeQuery(sql).executeUpdate();

             building = (Building) manager.createNativeQuery("SELECT * FROM buildings ORDER BY id DESC LIMIT 1", Building.class).getSingleResult();
        }

        return building;
    }

    @Transactional
    @Override
    public void update(Building building, BuildingDTO dto) throws IllegalAccessException {
        Map<String, Object> map = dto.toMap();

        String sql = helper.updateSQL("buildings", building.getId(), map);
        manager.createNativeQuery(sql, Building.class).executeUpdate();
    }

    @Transactional
    @Override
    public void delete(Building building) {
        String sql = "SELECT EXISTS(SELECT * FROM apartments WHERE building_id = " + building.getId();
        boolean exists = (boolean) manager.createNativeQuery(sql).getSingleResult();

        if (!exists)
            manager.createNativeQuery("DELETE FROM buildings WHERE id = " + building.getId());
    }
}