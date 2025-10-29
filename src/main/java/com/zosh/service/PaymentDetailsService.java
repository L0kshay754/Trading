package com.zosh.service;

import com.zosh.model.PaymentDetails;
import com.zosh.model.User;

public interface PaymentDetailsService {

	
	public PaymentDetails addPaymentDetails(String accountNumber, String accountHolderName , String ifsc, String bankName, User user);
	
	
	public PaymentDetails getUserPaymentDetails(User user);
	
	
	 
	
}
