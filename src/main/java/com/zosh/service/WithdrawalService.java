package com.zosh.service;

import java.util.List;

import com.zosh.model.User;
import com.zosh.model.Withdrawal;

public interface WithdrawalService {

	Withdrawal requestWithdrawal(Long amount , User user);
	
	Withdrawal procedWithwithdrawal(Long withdrawalId  , boolean accept) throws Exception;

	List<Withdrawal> getUsersWithdrawalHistory(User user);
	
	List<Withdrawal> getAllWithdrawalRequest();
	
}
