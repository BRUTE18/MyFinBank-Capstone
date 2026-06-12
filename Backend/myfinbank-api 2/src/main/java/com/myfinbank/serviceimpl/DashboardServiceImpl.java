package com.myfinbank.serviceimpl;

import org.springframework.stereotype.Service;

import com.myfinbank.dto.DashboardResponse;
import com.myfinbank.entity.LoanStatus;
import com.myfinbank.repository.LoanApplicationRepository;
import com.myfinbank.service.DashboardService;

@Service
public class DashboardServiceImpl implements DashboardService {

    private final LoanApplicationRepository loanRepository;

    public DashboardServiceImpl(LoanApplicationRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    @Override
    public DashboardResponse getDashboardStats() {

        long totalLoans = loanRepository.count();
        long pendingLoans = loanRepository.countByStatus(LoanStatus.PENDING);
        long underReviewLoans = loanRepository.countByStatus(LoanStatus.UNDER_REVIEW);
        long approvedLoans = loanRepository.countByStatus(LoanStatus.APPROVED);
        long rejectedLoans = loanRepository.countByStatus(LoanStatus.REJECTED);
        long abeyanceLoans = loanRepository.countByStatus(LoanStatus.ABEYANCE);

        return new DashboardResponse(
                totalLoans,
                pendingLoans,
                underReviewLoans,
                approvedLoans,
                rejectedLoans,
                abeyanceLoans
        );
    }
}