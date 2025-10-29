package com.zosh.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.zosh.domain.VerificationType;
import com.zosh.model.ForgotPasswordToken;
import com.zosh.model.User;
import com.zosh.model.VerficationCode;
import com.zosh.request.ForgotPasswordTokenRequest;
import com.zosh.request.ResetPasswordRequest;
import com.zosh.response.ApiResponse;
import com.zosh.response.AuthResponse;
import com.zosh.service.EmailService;
import com.zosh.service.ForgotPasswordService;
import com.zosh.service.UserService;
import com.zosh.service.VerficationCodeService;
import com.zosh.utils.OtpUtils;

@RestController
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private VerficationCodeService verficationCodeService;

	@Autowired
	private EmailService emailService;
	
	@Autowired
	private ForgotPasswordService forgotPasswordService;
	
	private String jwt;
	
	@GetMapping("/api/users/profile")
	public ResponseEntity<User> getUserProfile(@RequestHeader("Authorization") String jwt) throws Exception{
		User user=userService.findUserProfileByJwt(jwt);
		
		return new ResponseEntity<User>(user , HttpStatus.OK);
	}

	
	@PostMapping("/api/users/verification/{verificationType}/send-otp")
	public ResponseEntity<String> sendVerificationOtp(@RequestHeader("Authorization") String jwt, @PathVariable VerificationType verificationType) throws Exception{
		
		//this.jwt=jwt;
		User user=userService.findUserProfileByJwt(jwt);
		
		VerficationCode verficationCode=verficationCodeService.getVerficationCodeByUser(user.getId());
		
		if(verficationCode==null) {
			verficationCode=verficationCodeService.sendVerficationCode(user, verificationType);
		}
		
		if(verificationType.equals(VerificationType.EMAIL)) {
			emailService.sendVerificationOtpEmail(user.getEmail(), verficationCode.getOtp());
		}
		
		return new ResponseEntity<>("verification otp sent successfully" , HttpStatus.OK);
	}
	
	
	
	@PatchMapping("/api/users/enable-two-factor/verify-otp/{otp}")
	public ResponseEntity<User> enableTwoFactorAuthentication(@PathVariable String otp,
			@RequestHeader("Authorization") String jwt) throws Exception{
		User user=userService.findUserProfileByJwt(jwt);
		
		VerficationCode verficationCode=verficationCodeService.getVerficationCodeByUser(user);
		String sendTo=verficationCode.getVerificationType().equals(VerificationType.EMAIL)?
				verficationCode.getEmail() : verficationCode.getMobile();
		
		boolean isVerified=verficationCode.getOtp().equals(otp);
		if(isVerified) {
			User updatedUser=userService.enableTwoFactorAuthentication(verficationCode.getVerificationType(), sendTo, user);
		
			verficationCodeService.deleteVerficationCodeById(verficationCode);
			return new ResponseEntity<>(updatedUser,HttpStatus.OK);
		}
		
		throw new Exception("Wrong otp");
		
	}
	
	
	
	@PostMapping("/auth/users/reset-password/send-otp")
	public ResponseEntity<AuthResponse> sendForgotPasswordOtp( 
			@RequestBody ForgotPasswordTokenRequest req) throws Exception{
		
		//this.jwt=jwt;
		User user=userService.finduserByEmail(req.getSendTo());
		String otp=OtpUtils.generateOtp();
		UUID uuid=UUID.randomUUID();
		String id=uuid.toString();
		
		ForgotPasswordToken token=forgotPasswordService.findByUser(user.getId());
		
		if(token==null) {
			token=forgotPasswordService.createToken(user, id, otp,req.getVerificationType(),req.getSendTo());
		}
		
		if(req.getVerificationType().equals(VerificationType.EMAIL)) {
			emailService.sendVerificationOtpEmail(user.getEmail(), token.getOtp());
		}
		
		AuthResponse response=new AuthResponse();
		response.setSession(token.getId());
		response.setMessage("Password reset otp sent successfully");
		
		return new ResponseEntity<>(response , HttpStatus.OK);
	}
	
	
	
	
	
	@PatchMapping("/auth/users/reset-password/verify-otp")
	public ResponseEntity<ApiResponse> resetPassword(@RequestParam String id,@RequestBody ResetPasswordRequest req,
			@RequestHeader("Authorization") String jwt) throws Exception{
		
		
		ForgotPasswordToken forgotPasswordToken=forgotPasswordService.findById(id);
		boolean isVerified=forgotPasswordToken.getOtp().equals(req.getOtp());
		
		if(isVerified) {
			userService.updatePassword(forgotPasswordToken.getUser(), req.getPassword());
			ApiResponse res=new ApiResponse();
			res.setMessage("password update successfully");
			
			return new ResponseEntity<>(res, HttpStatus.ACCEPTED);
		}
		throw new Exception("Wrong otp");
		
	}
}
