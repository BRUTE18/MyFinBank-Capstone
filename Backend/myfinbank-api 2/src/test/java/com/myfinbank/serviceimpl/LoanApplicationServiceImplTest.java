package com.myfinbank.serviceimpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.myfinbank.dto.LoanApplicationRequest;
import com.myfinbank.dto.LoanApplicationResponse;
import com.myfinbank.entity.LoanApplication;
import com.myfinbank.entity.Role;
import com.myfinbank.entity.User;
import com.myfinbank.repository.LoanApplicationRepository;
import com.myfinbank.repository.UserRepository;

public class LoanApplicationServiceImplTest {

    @Mock
    private LoanApplicationRepository loanRepository;

    @Mock
    private UserRepository userRepository;

    private LoanApplicationServiceImpl loanService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        loanService = new LoanApplicationServiceImpl(loanRepository, userRepository);
    }

    @Test
    void testApplyLoanSuccess() {

        String loggedInEmail = "utkarsh@gmail.com";

        User customer = new User();
        customer.setId(1L);
        customer.setName("Utkarsh Raj");
        customer.setEmail(loggedInEmail);
        customer.setRole(Role.CUSTOMER);

        LoanApplicationRequest request = new LoanApplicationRequest();
        request.setVehicleName("Honda Activa");
        request.setVehiclePrice(new BigDecimal("95000"));
        request.setLoanAmount(new BigDecimal("80000"));
        request.setTenureMonths(24);
        request.setCustomerId(1L);

        LoanApplication savedLoan = new LoanApplication();
        savedLoan.setId(1L);
        savedLoan.setVehicleName("Honda Activa");
        savedLoan.setVehiclePrice(new BigDecimal("95000"));
        savedLoan.setLoanAmount(new BigDecimal("80000"));
        savedLoan.setTenureMonths(24);
        savedLoan.setInterestRate(new BigDecimal("9.5"));
        savedLoan.setEmi(new BigDecimal("3673.16"));
        savedLoan.setCustomer(customer);

        when(userRepository.findByEmail(loggedInEmail)).thenReturn(Optional.of(customer));
        when(loanRepository.save(any(LoanApplication.class))).thenReturn(savedLoan);

        LoanApplicationResponse response = loanService.applyLoan(request, loggedInEmail);

        assertEquals("Honda Activa", response.getVehicleName());
        assertEquals("Utkarsh Raj", response.getCustomerName());
        assertEquals("PENDING", response.getStatus());

        verify(loanRepository, times(1)).save(any(LoanApplication.class));
    }

    @Test
    void testGetLoansByLoggedInCustomer() {

        String loggedInEmail = "utkarsh@gmail.com";

        User customer = new User();
        customer.setId(1L);
        customer.setName("Utkarsh Raj");
        customer.setEmail(loggedInEmail);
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

        when(userRepository.findByEmail(loggedInEmail)).thenReturn(Optional.of(customer));
        when(loanRepository.findByCustomerId(1L)).thenReturn(List.of(loan));

        List<LoanApplicationResponse> response = loanService.getLoansByLoggedInCustomer(loggedInEmail);

        assertEquals(1, response.size());
        assertEquals("Honda Activa", response.get(0).getVehicleName());
        assertEquals("PENDING", response.get(0).getStatus());
    }

    @Test
    void testCustomerNotFoundWhileApplyingLoan() {

        String loggedInEmail = "unknown@gmail.com";

        LoanApplicationRequest request = new LoanApplicationRequest();
        request.setVehicleName("Honda Activa");
        request.setVehiclePrice(new BigDecimal("95000"));
        request.setLoanAmount(new BigDecimal("80000"));
        request.setTenureMonths(24);
        request.setCustomerId(1L);

        when(userRepository.findByEmail(loggedInEmail)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            loanService.applyLoan(request, loggedInEmail);
        });

        assertEquals("Logged in customer not found", exception.getMessage());
    }
}