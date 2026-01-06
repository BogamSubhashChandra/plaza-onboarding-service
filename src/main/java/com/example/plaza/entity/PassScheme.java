package com.example.plaza.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "pass_scheme")
public class PassScheme extends PanacheEntity {

    public String passType;

    public LocalDate validityStartDate;
    public LocalDate validityEndDate;

    @Column(columnDefinition = "jsonb")
    public String allowedTollPlazas;

    public String direction;
    public String numberOfTrips;

    @Column(precision = 10, scale = 2)
    public BigDecimal chargeAmount;
}


