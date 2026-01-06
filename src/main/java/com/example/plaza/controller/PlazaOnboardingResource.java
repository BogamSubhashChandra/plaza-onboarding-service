package com.example.plaza.controller;

import com.example.plaza.dto.*;
import com.example.plaza.service.*;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/api/plaza/onboarding")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class PlazaOnboardingResource {

    @Inject TollPlazaService tollPlazaService;
    @Inject ConcessionaireService concessionaireService;
    @Inject BankDetailsService bankDetailsService;
    @Inject LaneConfigurationService laneService;
    @Inject PassSchemeService passSchemeService;

    @POST @Path("/toll-plaza")
    public Object saveTollPlaza(TollPlazaDTO dto) {
        return tollPlazaService.save(dto);
    }

    @POST @Path("/concessionaire")
    public Object saveConcessionaire(ConcessionaireDTO dto) {
        return concessionaireService.save(dto);
    }

    @POST @Path("/bank-details")
    public Object saveBank(BankDetailsDTO dto) {
        return bankDetailsService.save(dto);
    }

    @POST @Path("/lane")
    public Object saveLane(LaneConfigurationDTO dto) {
        return laneService.save(dto);
    }

    @POST @Path("/pass-scheme")
    public Object savePass(PassSchemeDTO dto) {
        return passSchemeService.save(dto);
    }
}

