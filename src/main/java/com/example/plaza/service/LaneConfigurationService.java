package com.example.plaza.service;

import com.example.plaza.dto.LaneConfigurationDTO;
import com.example.plaza.entity.LaneConfiguration;
import com.example.plaza.util.JsonUtil;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class LaneConfigurationService {

    @Transactional
    public LaneConfiguration save(LaneConfigurationDTO dto) {

        LaneConfiguration e = new LaneConfiguration();
        e.laneId = dto.laneId;
        e.direction = dto.direction;

        // ✅ JSON conversion (required)
        e.vehicleClassesAllowed = JsonUtil.toJson(dto.vehicleClassesAllowed);
        e.fastagEquipmentDetails = JsonUtil.toJson(dto.fastagEquipmentDetails);

        e.persist();
        return e;
    }
}
