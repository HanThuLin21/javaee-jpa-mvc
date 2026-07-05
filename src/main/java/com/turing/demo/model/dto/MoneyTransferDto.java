package com.turing.demo.model.dto;

public record MoneyTransferDto(Long fromAcc,Long toAcc,Integer Amount) {

	public Long fromAcc() {
		return fromAcc;
	}

	public Long toAcc() {
		return toAcc;
	}

	public Integer Amount() {
		return Amount;
	}

}
