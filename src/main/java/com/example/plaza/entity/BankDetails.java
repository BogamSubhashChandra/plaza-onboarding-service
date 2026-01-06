package com.example.plaza.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "bank_details")
public class BankDetails extends PanacheEntity {

    public String bankName;
    public String branchName;
    public String accountNumber;
    public String ifscCode;

    public String cancelledCheque;
    public String escrowAccountDetails;
    public String revenueShareDetails;
}


