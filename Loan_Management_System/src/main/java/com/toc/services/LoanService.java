package com.toc.services;

import java.time.LocalDate;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.toc.entitys.Customer;
import com.toc.entitys.EmiShedule;
import com.toc.entitys.LoanApplication;
import com.toc.entitys.LoanDetails;
import com.toc.entitys.LoanStatus;
import com.toc.repository.EmiShedulerRepository;
import com.toc.repository.LoanApplicatioRepository;
import com.toc.repository.LoanDetailsRepository;

import jakarta.transaction.Transactional;
import lombok.NoArgsConstructor;

@Service
//@RequiredArgsConstructor
@Transactional
@NoArgsConstructor
public class LoanService {
	
	@Autowired
	private LoanApplicatioRepository applicationrepo;
	@Autowired
	private LoanDetailsRepository loandetailsrepo;
	@Autowired
	private EmiShedulerRepository emirepo;
	
	// Apply Loan
	public LoanApplication applyLoan(Customer customer, double ammount , int tenureMonths) {
		if(customer.getCreditScore()<650) {
			throw new RuntimeException("Loan Rejected : creadit score to low ");
		}
		
		LoanApplication loan=new LoanApplication();
		loan.setLoanAmmount(ammount);
		loan.setTanureMonths(tenureMonths);
		loan.setInterestRate(10.5);
		loan.setAppliedDate(LocalDate.now());
		loan.setStatus(LoanStatus.APPLIED);
		loan.setCustomer(customer);
		
		return applicationrepo.save(loan);
		
	}
	
	// Approve Loan 
	
	public LoanDetails approveLoan(Long loanId) {
		
		LoanApplication loan =applicationrepo.findById(loanId)
				.orElseThrow(()-> new RuntimeErrorException(null, "loan not found"));
		
		loan.setStatus(LoanStatus.APPROVED);
		applicationrepo.save(loan);
		
		 double emiAmount = calculateEmi(
				 loan.getLoanAmmount(),
					loan.getInterestRate(),
					loan.getTanureMonths()
	        );
		
		 LoanDetails detail =new LoanDetails();
		 detail.setApprovedammount(loan.getLoanAmmount());
		 detail.setEmiammount(emiAmount);
		 detail.setTenureMonths(loan.getTanureMonths());
		 detail.setIntrestRate(loan.getInterestRate());
		 detail.setStartDate(LocalDate.now());
		 detail.setEndDate(LocalDate.now().plusMonths(loan.getTanureMonths()));
		 detail.setLoanApplication(loan);
		 
		LoanDetails savedetail= loandetailsrepo.save(detail);
		
		creatEmiSchedule(savedetail);
		return savedetail;
		 
	}

	// EMI formula 
	

	private double calculateEmi(double principal , double annualRate , int months) {
		
		double monthlyRate=annualRate/(12*100);
		
		return (principal*monthlyRate*Math.pow(1+monthlyRate,months))/(Math.pow(1+monthlyRate,months)-1);
	}
	

	// EMI Scheduler 
	
	public void creatEmiSchedule(LoanDetails loanDetails) {
		
		for(int i=1;i<=loanDetails.getTenureMonths();i++) {
			EmiShedule em=new EmiShedule();
			em.setEmiNumber(i);
			em.setEmiammount(loanDetails.getEmiammount());
			em.setDueDate(loanDetails.getStartDate().plusMonths(i));
			em.setPaid(false);
			em.setLoanDetails(loanDetails);
			
			emirepo.save(em);
			
		}
		
	}
	

	

	
	
	

}
