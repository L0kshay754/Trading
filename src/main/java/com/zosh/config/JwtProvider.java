package com.zosh.config;

import java.sql.Date;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

import javax.crypto.SecretKey;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import io.jsonwebtoken.Claims;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

public class JwtProvider {
	
	private static SecretKey key= Keys.hmacShaKeyFor(JwtConstant.SCREATE_KEY.getBytes());

	public static String generateToken(Authentication auth) {
		Collection<? extends GrantedAuthority> authorities=auth.getAuthorities();
		String roles=populateAuthorities(authorities);
		
		long now = System.currentTimeMillis();
        long expiry = now + 86400000; // 24 hours
		
		String jwt = Jwts.builder()
                .issuedAt(new Date(now))                    // ✅ java.util.Date
                .expiration(new Date(expiry))               // ✅ java.util.Date
                .claim("email", auth.getName())
                .claim("authorities", roles)
                .signWith(key)
                .compact();	
		
		return jwt;
	}

	
	public static String getEmailFromToken(String token) {
		token=token.substring(7);
		
		Claims claims = Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();

        String email = String.valueOf(claims.get("emails"));
		
		return email;
	}
	
	private static String populateAuthorities(Collection<? extends GrantedAuthority> authorities) {
		Set<String> auth=new HashSet<>();
		for(GrantedAuthority ga:authorities) {
			auth.add(ga.getAuthority());
		}
		
		return String.join(",", auth);
	}
}
