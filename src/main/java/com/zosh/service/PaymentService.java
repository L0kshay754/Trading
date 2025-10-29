package com.zosh.service;

import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;
import com.zosh.domain.PaymentMethod;
import com.zosh.model.PaymentOrder;
import com.zosh.model.User;
import com.zosh.response.PaymentResponse;

public interface PaymentService {

	PaymentOrder createOrder(User user , Long amount ,PaymentMethod paymentMethod);
	
	PaymentOrder getPaymentOrderById(Long id) throws Exception;
	
	Boolean ProceedPaymentOrder(PaymentOrder paymentOrder , String paymentId) throws RazorpayException;


	PaymentResponse createRazorpayPaymentLink(User user ,Long amount) throws RazorpayException;
	
//	PaymentResponse createStripePaymentLink(User user , Long amount , PaymentOrder order) throws StripeException; 	

//	PaymentResponse createStripePaymentLink(User user, Long amount, Long orderId) throws Exception;
//
	PaymentResponse createStripePaymentLink(User user, Long amount, Long orderId) throws StripeException;


//	PaymentResponse createStripePaymentLink(User user, Long amount, PaymentOrder order);


	
	
}
