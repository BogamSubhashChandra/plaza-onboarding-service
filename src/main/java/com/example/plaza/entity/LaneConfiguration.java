package com.example.plaza.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "lane_configuration")
public class LaneConfiguration extends PanacheEntity {

    public String laneId;
    public String direction;

    @Column(columnDefinition = "jsonb")
    public String vehicleClassesAllowed;

    @Column(columnDefinition = "jsonb")
    public String fastagEquipmentDetails;
}

