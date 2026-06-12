package com.myfinbank.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.myfinbank.dto.ApprovalHistoryResponse;
import com.myfinbank.dto.ApprovalRequest;
import com.myfinbank.dto.LoanApplicationResponse;
import com.myfinbank.entity.ApprovalHistory;
import com.myfinbank.entity.LoanApplication;
import com.myfinbank.entity.LoanStatus;
import com.myfinbank.entity.Role;
import com.myfinbank.entity.User;
import com.myfinbank.repository.ApprovalHistoryRepository;
import com.myfinbank.repository.LoanApplicationRepository;
import com.myfinbank.repository.UserRepository;
import com.myfinbank.service.ApprovalService;

@Service
public class ApprovalServiceImpl implements ApprovalService {

    private final LoanApplicationRepository loanRepository;
    private final UserRepository userRepository;
    private final ApprovalHistoryRepository approvalHistoryRepository;

    public ApprovalServiceImpl(LoanApplicationRepository loanRepository,
                               UserRepository userRepository,
                               ApprovalHistoryRepository approvalHistoryRepository) {
        this.loanRepository = loanRepository;
        this.userRepository = userRepository;
        this.approvalHistoryRepository = approvalHistoryRepository;
    }

    @Override
    public LoanApplicationResponse updateLoanStatus(ApprovalRequest request) {

        LoanApplication loan = loanRepository.findById(request.getLoanId())
                .orElseThrow(() -> new RuntimeException("Loan application not found"));

        User performer = userRepository.findById(request.getPerformedBy())
                .orElseThrow(() -> new RuntimeException("User not found"));

        LoanStatus action = LoanStatus.valueOf(request.getAction().toUpperCase());

        if (action == LoanStatus.UNDER_REVIEW && performer.getRole() != Role.LOAN_OFFICER) {
            throw new RuntimeException("Only Loan Officer can mark application as UNDER_REVIEW");
        }

        if ((action == LoanStatus.APPROVED || action == LoanStatus.REJECTED || action == LoanStatus.ABEYANCE)
                && performer.getRole() != Role.MANAGER) {
            throw new RuntimeException("Only Manager can approve, reject, or put loan in abeyance");
        }

        loan.setStatus(action);
        LoanApplication updatedLoan = loanRepository.save(loan);

        ApprovalHistory history = new ApprovalHistory();
        history.setLoanApplication(updatedLoan);
        history.setPerformedBy(performer);
        history.setAction(action.name());
        history.setRemarks(request.getRemarks());

        approvalHistoryRepository.save(history);

        return mapToLoanResponse(updatedLoan);
    }

    @Override
    public List<ApprovalHistoryResponse> getHistoryByLoanId(Long loanId, String loggedInEmail) {

        LoanApplication loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan application not found"));

        User loggedInUser = userRepository.findByEmail(loggedInEmail)
                .orElseThrow(() -> new RuntimeException("Logged in user not found"));

        if (loggedInUser.getRole() == Role.CUSTOMER) {
            if (!loan.getCustomer().getEmail().equals(loggedInEmail)) {
                throw new RuntimeException("You are not allowed to view another customer's loan history");
            }
        }

        return approvalHistoryRepository.findByLoanApplicationId(loanId)
                .stream()
                .map(history -> new ApprovalHistoryResponse(
                        history.getId(),
                        history.getLoanApplication().getId(),
                        history.getAction(),
                        history.getRemarks(),
                        history.getPerformedBy().getName(),
                        history.getPerformedBy().getRole().name(),
                        history.getActionDate()
                ))
                .toList();
    }

    private LoanApplicationResponse mapToLoanResponse(LoanApplication loan) {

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