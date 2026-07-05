package com.turing.demo.service;

import java.util.List;

import com.turing.demo.exception.FinancialException;
import com.turing.demo.model.BankAccount;

public interface MoneyTransferService {

	void transfer(Long fromAcc,Long toAcc,Integer amount) throws FinancialException;
	
	List<BankAccount> amountBalance();
}
