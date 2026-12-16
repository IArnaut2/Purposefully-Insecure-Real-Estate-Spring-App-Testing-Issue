package com.example.realestate.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "apartments")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Apartment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private int unit;
    @Column(nullable = false)
    private int roomCount;
    @Column(nullable = false)
    private int area;
    @Column(nullable = false)
    private int floor;
    @Column(nullable = false)
    private String condition;
    @Column(nullable = false)
    private String heating;
    @Column(nullable = false)
    private String furnished;
    @Column(nullable = false)
    private boolean ac;
    @Column(nullable = false)
    private boolean phone;
    @Column(nullable = false)
    private boolean television;
    @Column(nullable = false)
    private boolean internet;

    @ManyToOne
    @JoinColumn(name = "building_id", nullable = false) // [1]
    private Building building;

    @OneToMany(mappedBy = "apartment", cascade = CascadeType.ALL)
    private Set<Listing> listings = new HashSet<>();
}

// [1] https://www.baeldung.com/jpa-hibernate-associations#1-one-to-many-bidirectional-association
