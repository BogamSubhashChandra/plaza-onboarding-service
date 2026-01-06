package com.example.plaza.service;

import com.example.plaza.dto.TollPlazaDTO;
import com.example.plaza.entity.TollPlaza;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class TollPlazaService {

    @Transactional
    public TollPlaza save(TollPlazaDTO dto) {
        TollPlaza e = new TollPlaza();
        e.tollPlazaName = dto.tollPlazaName;
        e.projectName = dto.projectName;
        e.location = dto.location;
        e.nearestCityDistrictState = dto.nearestCityDistrictState;
        e.tollPlazaId = dto.tollPlazaId;
        e.latitude = dto.latitude;
        e.longitude = dto.longitude;
        e.tollPlazaType = dto.tollPlazaType;
        e.numberOfLanes = dto.numberOfLanes;
        e.fastagLanes = dto.fastagLanes;
        e.hybridLanes = dto.hybridLanes;
        e.cashLanes = dto.cashLanes;
        e.persist();
        return e;
    }
}
