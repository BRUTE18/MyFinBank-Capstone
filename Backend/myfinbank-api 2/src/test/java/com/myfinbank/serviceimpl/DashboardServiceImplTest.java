package com.myfinbank.serviceimpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.myfinbank.dto.DashboardResponse;
import com.myfinbank.entity.LoanStatus;
import com.myfinbank.repository.LoanApplicationRepository;

public class DashboardServiceImplTest {

    @Mock
    private LoanApplicationRepository loanRepository;

    private DashboardServiceImpl dashboardService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        dashboardService = new DashboardServiceImpl(loanRepository);
    }

    @Test
    void testDashboardStats() {

        when(loanRepository.count()).thenReturn(10L);

        when(loanRepository.countByStatus(LoanStatus.PENDING))
                .thenReturn(3L);

        when(loanRepository.countByStatus(LoanStatus.UNDER_REVIEW))
                .thenReturn(2L);

        when(loanRepository.countByStatus(LoanStatus.APPROVED))
                .thenReturn(4L);

        when(loanRepository.countByStatus(LoanStatus.REJECTED))
                .thenReturn(1L);

        when(loanRepository.countByStatus(LoanStatus.ABEYANCE))
                .thenReturn(0L);

        DashboardResponse response =
                dashboardService.getDashboardStats();

        assertEquals(10, response.getTotalLoans());
        assertEquals(3, response.getPendingLoans());
        assertEquals(2, response.getUnderReviewLoans());
        assertEquals(4, response.getApprovedLoans());
        assertEquals(1, response.getRejectedLoans());
        assertEquals(0, response.getAbeyanceLoans());
    }
}