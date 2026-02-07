package com.secure;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.security.Key;

import io.jsonwebtoken.security.Keys;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Service
public class JwtService {
	public static final String SECRET = "mySuperSecretKeyForJwtSigning12345";

	public String generateToken(String username, String role) {
		Map<String, Object> claims = new HashMap<>();
		claims.put("Role", role);
		return Jwts.builder().setSubject(username).setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 30)).addClaims(claims)
				.signWith(getSignKey(), SignatureAlgorithm.HS256).compact();

	}

	private Key getSignKey() {
		return Keys.hmacShaKeyFor(SECRET.getBytes());
	}

	public Claims verifySignatureAndExractAllClaims(String token) {
		Claims claims = Jwts.parserBuilder().setSigningKey(getSignKey()).build().parseClaimsJws(token).getBody();
		return claims;
	}

	public String extractUsername(String token) {
		return verifySignatureAndExractAllClaims(token).getSubject();
	}

	public Date getExpiration(String token) {
		return verifySignatureAndExractAllClaims(token).getExpiration();
	}

	public Boolean isTokenExpired(String token) {
		return getExpiration(token).before(new Date());
	}
}
