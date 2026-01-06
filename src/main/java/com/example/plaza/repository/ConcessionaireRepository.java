package com.example.plaza.repository;

import com.example.plaza.entity.Concessionaire;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ConcessionaireRepository implements PanacheRepository<Concessionaire> {}
