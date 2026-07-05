package com.turing.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.turing.demo.exception.FinancialException;
import com.turing.demo.model.BankAccount;
import com.turing.demo.service.MoneyTransferService;

@RestController
@RequestMapping(value = "api")
public class MoneyTransferController {

	@Autowired
	MoneyTransferService transferService;
	
	@GetMapping("transfer/{from}/{to}/{amount}")
	public String moneyTransfer(@PathVariable Long from,
								@PathVariable Long to,
								@PathVariable Integer amount) throws FinancialException{
		this.transferService.transfer(from, to, amount);
		return "done";
	}
	
	@GetMapping("transfer/all")
	public List<BankAccount> getAllAccounts(){
		List<BankAccount> accounts = this.transferService.amountBalance();
		accounts.forEach(System.err::println);
		return accounts;
	}
}
