package com.zosh.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zosh.domain.VerificationType;
import com.zosh.model.User;
import com.zosh.model.VerficationCode;
import com.zosh.repository.VerficationCodeRepository;
import com.zosh.utils.OtpUtils;


@Service
public class VerficationCodeServiceImpl implements VerficationCodeService{
	
	@Autowired
	private VerficationCodeRepository verficationCodeRepository;

	public VerficationCode sendVerficationCode(User user , VerificationType verficationType) {
		VerficationCode verficationCode1=new VerficationCode();
		verficationCode1.setOtp(OtpUtils.generateOtp());
		verficationCode1.setVerificationType(verficationType);
		verficationCode1.setUser(user);
		
		return verficationCodeRepository.save(verficationCode1);
	}

	@Override
	public VerficationCode getVerficationCodeById(Long id) throws Exception {
		Optional<VerficationCode> verficationCode=verficationCodeRepository.findById(id);
		if(verficationCode.isPresent()) {
			return verficationCode.get();
		}
		
		throw new Exception("verification code not found");
	}

	@Override
	public VerficationCode getVerficationCodeByUser(Long userId) {
		return verficationCodeRepository.findByUserId(userId);
	}

	@Override
	public void deleteVerficationCodeById(VerficationCode verficationCode) {
		verficationCodeRepository.delete(verficationCode);
		
	}

	@Override
	public VerficationCode getVerficationCodeByUser(User user) {
		// TODO Auto-generated method stub
		return null;
	}

}
