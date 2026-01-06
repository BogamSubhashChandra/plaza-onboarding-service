package com.example.plaza.service;

import com.example.plaza.dto.PassSchemeDTO;
import com.example.plaza.dto.TollPlazaDTO;
import com.example.plaza.entity.PassScheme;
import com.example.plaza.entity.TollPlaza;
import com.example.plaza.util.JsonUtil;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class PassSchemeService {

    @Transactional
    public PassScheme save(PassSchemeDTO dto) {

        PassScheme e = new PassScheme();

        e.passType = dto.passType;
        e.validityStartDate = dto.validityStartDate;
        e.validityEndDate = dto.validityEndDate;

        // ✅ JSONB conversion
        e.allowedTollPlazas = JsonUtil.toJson(dto.allowedTollPlazas);

        e.direction = dto.direction;
        e.numberOfTrips = dto.numberOfTrips;
        e.chargeAmount = dto.chargeAmount;

        e.persist();
        return e;
    }
}