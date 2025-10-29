package com.zosh.service;

import org.springframework.stereotype.Service;

import com.zosh.domain.VerificationType;
import com.zosh.model.User;

@Service
public interface UserService {
	
	public User findUserProfileByJwt(String jwt) throws Exception;
	public User finduserByEmail(String email) throws Exception;
	public User findById(Long userId) throws Exception;
	
	
	
	public User enableTwoFactorAuthentication(VerificationType verficationType ,String sendTo ,User user);
	
	User updatePassword(User user , String newPassword);
	
}
