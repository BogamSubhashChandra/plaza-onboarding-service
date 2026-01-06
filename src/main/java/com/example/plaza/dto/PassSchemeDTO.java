package com.example.plaza.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PassSchemeDTO {
    public String passType;
    public LocalDate validityStartDate;
    public LocalDate validityEndDate;
    public Object allowedTollPlazas;
    public String direction;
    public String numberOfTrips;
    public BigDecimal chargeAmount;
}
