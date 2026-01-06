package com.example.plaza.repository;

import com.example.plaza.entity.*;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class LaneConfigurationRepository implements PanacheRepository<LaneConfiguration> {}
