package com.turing.demo.repository.transaction;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.turing.demo.exception.FinancialException;
import com.turing.demo.service.MoneyTransferService;

@Rollback(false)
@SpringBootTest
public class TestTransaction {

	@Autowired
	MoneyTransferService transferService;
	
	@Test
	void testTransfer() {
		try {
			this.transferService.transfer(1L, 2L, -2000);
		} catch (FinancialException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
