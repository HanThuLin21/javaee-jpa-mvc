package com.turing.demo.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turing.demo.exception.FinancialException;
import com.turing.demo.model.BankAccount;
import com.turing.demo.repository.BankAccountRepository;
import com.turing.demo.service.MoneyTransferService;

import jakarta.transaction.Transactional;

@Service
public class MoneyTransferServiceImpl implements MoneyTransferService{

	@Autowired
	BankAccountRepository bankAccRepo;
	
	@Transactional(rollbackOn = {FinancialException.class})
	@Override
	public void transfer(Long fromAcc, Long toAcc, Integer amount) throws FinancialException {
		this.debit(fromAcc, amount);//-
		this.credit(toAcc, amount);//+
	}

	void debit(Long fromAcc,Integer amount) throws FinancialException {
		Optional<BankAccount> result = this.bankAccRepo.getAccountById(fromAcc);
		
		if(result.isPresent()) {
			BankAccount account = result.get();
			if(account.getBalance() >= amount) {
				 account.setBalance(account.getBalance()-amount);
				 this.bankAccRepo.save(account);
			}else {
				throw new FinancialException("Invalid debit ammount");
			}	
		}else {
			throw new FinancialException("Invalid Account");
		}
	}
	
	void credit(Long toAcc,Integer amount) throws FinancialException {
		Optional<BankAccount> result = this.bankAccRepo.getAccountById(toAcc);
		System.out.println("Account Name " + result.get().getAccountName());
		
		if(result.isPresent()) {
			BankAccount account = result.get();
			 if(amount > 0 ) {
				 account.setBalance(account.getBalance() + amount);
				 this.bankAccRepo.save(account);
			 }else {
				 throw new FinancialException("Invalid credit ammount");
			 }
		}else {
			throw new FinancialException("Invalid Account");
		}
	}

	@Override
	public List<BankAccount> amountBalance() {
		 List<BankAccount> accounts = this.bankAccRepo.findAll();
		 return accounts;
	}
}
