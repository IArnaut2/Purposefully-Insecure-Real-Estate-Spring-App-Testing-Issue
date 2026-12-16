package com.example.realestate.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "buildings")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Building {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String city;
    @Column
    private String street;
    @Column(name="floorCount", nullable = false)
    private int floorCount;
    @Column(nullable = false)
    private boolean elevator;
    @Column(nullable = false)
    private boolean parking;
    @Column(nullable = false)
    private boolean garage;
    @Column(nullable = false)
    private boolean cctv;
    @Column(nullable = false)
    private boolean intercom;

    @OneToMany(fetch = FetchType.EAGER, mappedBy = "building", cascade = CascadeType.ALL) // [1][2]
    private Set<Apartment> apartments;
}

// [1] https://www.baeldung.com/jpa-hibernate-associations#1-one-to-many-bidirectional-association
// [2] https://www.baeldung.com/hibernate-initialize-proxy-exception#3-usingfetchtypeeager-strategy