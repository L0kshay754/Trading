package com.zosh.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import com.zosh.config.JwtProvider;
import com.zosh.domain.VerificationType;
import com.zosh.model.TwoFactorAuth;
import com.zosh.model.User;
import com.zosh.repository.UserRepository;

@Service
@RestController
public class UserServiceImpl implements UserService{
	@Autowired
	private UserRepository userRepository;

	@Override
	public User findUserProfileByJwt(String jwt) throws Exception {
		String email=JwtProvider.getEmailFromToken(jwt);
		User user=userRepository.findByEmail(email);
		
		if(user==null) {
			throw new Exception("user not found");
		}
		return user;
	}

	@Override
	public User finduserByEmail(String email) throws Exception {
		User user=userRepository.findByEmail(email);
		
		if(user==null) {
			throw new Exception("user not found");
		}
		return user;
	}

	@Override
	public User findById(Long userId) throws Exception {
		Optional<User> user=userRepository.findById(userId);
		if(user.isEmpty()) {
			throw new Exception("user not found");
		}
		return user.get();
	}

	

	@Override
	public User enableTwoFactorAuthentication(VerificationType verficationType, String sendTo, User user) {
		TwoFactorAuth twoFactorAuth=new TwoFactorAuth();
		twoFactorAuth.setEnabled(true);
		twoFactorAuth.setSendTo(verficationType);
		
		user.setTwoFactorAuth(twoFactorAuth);
		
		return userRepository.save(user);
	}

	
	@Override
	public User updatePassword(User user, String newPassword) {
		user.setPassword(newPassword);
		return userRepository.save(user);
	}

}
