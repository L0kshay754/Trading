package com.zosh.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zosh.model.Coin;

public interface CoinRepository extends JpaRepository<Coin, Long>{

	Optional<Coin> findById(Long coinId);

}
