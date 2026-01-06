    package com.example.plaza.service;

    import com.example.plaza.dto.BankDetailsDTO;
    import com.example.plaza.entity.BankDetails;
    import jakarta.enterprise.context.ApplicationScoped;
    import jakarta.transaction.Transactional;

@ApplicationScoped
public class BankDetailsService {

    @Transactional
    public BankDetails save(BankDetailsDTO dto) {
        BankDetails e = new BankDetails();
        e.accountNumber = dto.accountNumber;
        e.bankName = dto.bankName;
        e.branchName = dto.branchName;
        e.escrowAccountDetails = dto.escrowAccountDetails;
        e.cancelledCheque = dto.cancelledCheque;
        e.ifscCode = dto.ifscCode;
        e.revenueShareDetails = dto.revenueShareDetails;
        e.persist();
        return e;
    }
}
