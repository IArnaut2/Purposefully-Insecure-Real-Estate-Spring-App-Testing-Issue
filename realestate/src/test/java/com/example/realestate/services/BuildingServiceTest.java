package com.example.realestate.services;

import com.example.realestate.dto.BuildingDTO;
import com.example.realestate.mappers.BuildingMapper;
import com.example.realestate.models.Building;
import com.example.realestate.repositories.BuildingRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.contains;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(SpringExtension.class)
@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD) // [1]
public class BuildingServiceTest {
    @Autowired
    private BuildingService service;

    @Autowired
    private BuildingRepository repository;

    private BuildingDTO dto = BuildingDTO.builder()
        .city("City")
        .street("John Doe 1")
        .floorCount(1)
        .elevator(0)
        .parking(0)
        .garage(0)
        .cctv(0)
        .intercom(0)
        .build();

    @Test
    public void when_building_findOrCreate_find() throws IllegalAccessException {
        // Arrange
        Building building = BuildingMapper.toEntity(dto);
        repository.save(building);

        // Act
        building = service.findOrCreate(dto);

        // Assert
        assertThat(repository.findAll(), contains(building));
        assertTrue(repository.count() > 0);
    }

    @Test
    public void when_building_findOrCreate_create() throws IllegalAccessException {
        // Act
        Building building = service.findOrCreate(dto);

        // Assert
        assertThat(repository.findAll(), contains(building));
        assertTrue(repository.count() > 0);
    }
}

// [1] https://stackoverflow.com/a/37246354