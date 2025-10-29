package com.zosh.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zosh.model.VerficationCode;

public interface VerficationCodeRepository extends JpaRepository<VerficationCode, Long>{

	public VerficationCode findByUserId(Long userId) ;
	
}
