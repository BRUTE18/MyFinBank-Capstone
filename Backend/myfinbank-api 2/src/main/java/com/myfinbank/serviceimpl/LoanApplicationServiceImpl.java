package com.myfinbank.serviceimpl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.springframework.stereotype.Service;

import com.myfinbank.dto.LoanApplicationRequest;
import com.myfinbank.dto.LoanApplicationResponse;
import com.myfinbank.entity.LoanApplication;
import com.myfinbank.entity.User;
import com.myfinbank.repository.LoanApplicationRepository;
import com.myfinbank.repository.UserRepository;
import com.myfinbank.service.LoanApplicationService;

@Service
public class LoanApplicationServiceImpl implements LoanApplicationService {

    private final LoanApplicationRepository loanRepository;
    private final UserRepository userRepository;

    public LoanApplicationServiceImpl(LoanApplicationRepository loanRepository,
                                      UserRepository userRepository) {
        this.loanRepository = loanRepository;
        this.userRepository = userRepository;
    }

    @Override
    public LoanApplicationResponse applyLoan(LoanApplicationRequest request, String loggedInEmail) {

        User customer = userRepository.findByEmail(loggedInEmail)
                .orElseThrow(() -> new RuntimeException("Logged in customer not found"));

        if (customer.getAnnualIncome() == null ||
                customer.getAnnualIncome().compareTo(new BigDecimal("300000")) < 0) {
            throw new RuntimeException("Annual income must be at least 3 LPA to apply for loan");
        }

        long existingLoans = loanRepository.countByCustomerId(customer.getId());

        if (existingLoans >= 2) {
            throw new RuntimeException("You already have 2 loans. You cannot apply for a 3rd loan");
        }

        BigDecimal interestRate = new BigDecimal("9.5");

        BigDecimal emi = calculateEmi(
                request.getLoanAmount(),
                interestRate,
                request.getTenureMonths()
        );

        LoanApplication loan = new LoanApplication();
        loan.setVehicleName(request.getVehicleName());
        loan.setVehiclePrice(request.getVehiclePrice());
        loan.setLoanAmount(request.getLoanAmount());
        loan.setTenureMonths(request.getTenureMonths());
        loan.setInterestRate(interestRate);
        loan.setEmi(emi);
        loan.setCustomer(customer);

        LoanApplication savedLoan = loanRepository.save(loan);

        return mapToResponse(savedLoan);
    }

    @Override
    public List<LoanApplicationResponse> getAllLoans() {
        return loanRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<LoanApplicationResponse> getLoansByLoggedInCustomer(String loggedInEmail) {

        User customer = userRepository.findByEmail(loggedInEmail)
                .orElseThrow(() -> new RuntimeException("Logged in customer not found"));

        return loanRepository.findByCustomerId(customer.getId())
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private BigDecimal calculateEmi(BigDecimal principal, BigDecimal annualRate, Integer tenureMonths) {

        BigDecimal monthlyRate = annualRate
                .divide(new BigDecimal("12"), 10, RoundingMode.HALF_UP)
                .divide(new BigDecimal("100"), 10, RoundingMode.HALF_UP);

        BigDecimal onePlusRPowerN = BigDecimal.ONE.add(monthlyRate).pow(tenureMonths);

        BigDecimal numerator = principal.multiply(monthlyRate).multiply(onePlusRPowerN);
        BigDecimal denominator = onePlusRPowerN.subtract(BigDecimal.ONE);

        return numerator.divide(denominator, 2, RoundingMode.HALF_UP);
    }

    private LoanApplicationResponse mapToResponse(LoanApplication loan) {

        return new LoanApplicationResponse(
                loan.getId(),
                loan.getVehicleName(),
                loan.getVehiclePrice(),
                loan.getLoanAmount(),
                loan.getTenureMonths(),
                loan.getInterestRate(),
                loan.getEmi(),
                loan.getStatus().name(),
                loan.getCustomer().getName(),
                loan.getAppliedAt()
        );
    }
}