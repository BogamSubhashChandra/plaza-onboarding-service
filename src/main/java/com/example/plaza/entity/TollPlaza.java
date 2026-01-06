package com.example.plaza.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "plaza")
public class TollPlaza extends PanacheEntity {

    public String tollPlazaName;
    public String projectName;
    public String location;
    public String nearestCityDistrictState;
    public String tollPlazaId;

    public Double latitude;
    public Double longitude;

    // Stored as plain text
    public String tollPlazaType;

    public Integer numberOfLanes;
    public Integer fastagLanes;
    public Integer hybridLanes;
    public Integer cashLanes;
}

