package com.zosh.service;

import com.zosh.domain.VerificationType;
import com.zosh.model.User;
import com.zosh.model.VerficationCode;

public interface VerficationCodeService {
 
	VerficationCode sendVerficationCode(User user ,VerificationType verficationType);

	
	VerficationCode getVerficationCodeById(Long id) throws Exception;
	
	VerficationCode getVerficationCodeByUser(Long userId);
	
//	Boolean verifiyOtp=String otp , Ve
	
	void deleteVerficationCodeById(VerficationCode verficationCode);


	VerficationCode getVerficationCodeByUser(User user); 
	
	
}
