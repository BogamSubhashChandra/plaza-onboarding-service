package com.example.plaza.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "concessionaire")
public class Concessionaire extends PanacheEntity {

    public String companyName;
    public String registeredOfficeAddress;
    public String siteOfficeAddress;

    public String authorizedSignatoryName;
    public String designation;

    public String mobileNumber;
    public String emailId;

    @Column(columnDefinition = "jsonb")
    public String documents;
}
