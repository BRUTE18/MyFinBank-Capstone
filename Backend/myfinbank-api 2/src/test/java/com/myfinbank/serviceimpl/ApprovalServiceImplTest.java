package com.myfinbank.serviceimpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.myfinbank.dto.ApprovalRequest;
import com.myfinbank.dto.LoanApplicationResponse;
import com.myfinbank.entity.ApprovalHistory;
import com.myfinbank.entity.LoanApplication;
import com.myfinbank.entity.Role;
import com.myfinbank.entity.User;
import com.myfinbank.repository.ApprovalHistoryRepository;
import com.myfinbank.repository.LoanApplicationRepository;
import com.myfinbank.repository.UserRepository;

public class ApprovalServiceImplTest {

    @Mock
    private LoanApplicationRepository loanRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private ApprovalHistoryRepository approvalHistoryRepository;

    private ApprovalServiceImpl approvalService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        approvalService = new ApprovalServiceImpl(loanRepository, userRepository, approvalHistoryRepository);
    }

    @Test
    void testLoanOfficerCanMarkUnderReview() {

        User customer = new User();
        customer.setId(1L);
        customer.setName("Utkarsh Raj");
        customer.setRole(Role.CUSTOMER);

        LoanApplication loan = new LoanApplication();
        loan.setId(1L);
        loan.setVehicleName("Honda Activa");
        loan.setVehiclePrice(new BigDecimal("95000"));
        loan.setLoanAmount(new BigDecimal("80000"));
        loan.setTenureMonths(24);
        loan.setInterestRate(new BigDecimal("9.5"));
        loan.setEmi(new BigDecimal("3673.16"));
        loan.setCustomer(customer);

        User officer = new User();
        officer.setId(2L);
        officer.setName("Loan Officer");
        officer.setRole(Role.LOAN_OFFICER);

        ApprovalRequest request = new ApprovalRequest();
        request.setLoanId(1L);
        request.setAction("UNDER_REVIEW");
        request.setRemarks("Application reviewed");
        request.setPerformedBy(2L);

        when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));
        when(userRepository.findById(2L)).thenReturn(Optional.of(officer));
        when(loanRepository.save(any(LoanApplication.class))).thenReturn(loan);

        LoanApplicationResponse response = approvalService.updateLoanStatus(request);

        assertEquals("UNDER_REVIEW", response.getStatus());
        verify(approvalHistoryRepository, times(1)).save(any(ApprovalHistory.class));
    }

    @Test
    void testManagerCanApproveLoan() {

        User customer = new User();
        customer.setId(1L);
        customer.setName("Utkarsh Raj");
        customer.setRole(Role.CUSTOMER);

        LoanApplication loan = new LoanApplication();
        loan.setId(1L);
        loan.setVehicleName("Honda Activa");
        loan.setVehiclePrice(new BigDecimal("95000"));
        loan.setLoanAmount(new BigDecimal("80000"));
        loan.setTenureMonths(24);
        loan.setInterestRate(new BigDecimal("9.5"));
        loan.setEmi(new BigDecimal("3673.16"));
        loan.setCustomer(customer);

        User manager = new User();
        manager.setId(3L);
        manager.setName("Manager");
        manager.setRole(Role.MANAGER);

        ApprovalRequest request = new ApprovalRequest();
        request.setLoanId(1L);
        request.setAction("APPROVED");
        request.setRemarks("Loan approved");
        request.setPerformedBy(3L);

        when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));
        when(userRepository.findById(3L)).thenReturn(Optional.of(manager));
        when(loanRepository.save(any(LoanApplication.class))).thenReturn(loan);

        LoanApplicationResponse response = approvalService.updateLoanStatus(request);

        assertEquals("APPROVED", response.getStatus());
    }

    @Test
    void testCustomerCannotApproveLoan() {

        LoanApplication loan = new LoanApplication();
        loan.setId(1L);

        User customer = new User();
        customer.setId(1L);
        customer.setName("Utkarsh Raj");
        customer.setRole(Role.CUSTOMER);

        ApprovalRequest request = new ApprovalRequest();
        request.setLoanId(1L);
        request.setAction("APPROVED");
        request.setPerformedBy(1L);

        when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));
        when(userRepository.findById(1L)).thenReturn(Optional.of(customer));

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            approvalService.updateLoanStatus(request);
        });

        assertEquals("Only Manager can approve, reject, or put loan in abeyance", exception.getMessage());
    }
}