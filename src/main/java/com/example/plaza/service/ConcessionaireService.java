package com.example.plaza.service;

import com.example.plaza.dto.ConcessionaireDTO;
import com.example.plaza.dto.TollPlazaDTO;
import com.example.plaza.entity.TollPlaza;
import com.example.plaza.entity.Concessionaire;
import com.example.plaza.util.JsonUtil;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ConcessionaireService {
    @Transactional
    public Concessionaire save(ConcessionaireDTO dto) {
        Concessionaire e = new Concessionaire();
        e.companyName = dto.companyName;
        e.registeredOfficeAddress = dto.registeredOfficeAddress;
        e.siteOfficeAddress = dto.siteOfficeAddress;
        e.authorizedSignatoryName = dto.authorizedSignatoryName;
        e.designation = dto.designation;
        e.mobileNumber = dto.mobileNumber;
        e.emailId = dto.emailId;
        e.documents = JsonUtil.toJson(dto.documents);
        e.persist();
        return e;
    }
}

