package com.secure;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

	@Autowired
	private JwtService jwtSvc;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String authHeader = request.getHeader("Authorization");
		String token = null;
		if (authHeader != null && authHeader.startsWith("Bearer")) {
			token = authHeader.substring(7);

		}
		if (token != null && SecurityContextHolder.getContext().getAuthentication() == null) {
			Claims claims = jwtSvc.verifySignatureAndExractAllClaims(token);
			// String role = claims.get("Role",String.class);
			Role role = Role.valueOf("ROLE_" + claims.get("Role", String.class));
			List<SimpleGrantedAuthority> simpleGrantedAuthority = new ArrayList();
			simpleGrantedAuthority.add(new SimpleGrantedAuthority(role.name()));
			role.getPermissions().forEach(permission -> {
				simpleGrantedAuthority.add(new SimpleGrantedAuthority(permission.name()));
			});
			if (!jwtSvc.isTokenExpired(token)) {

				UsernamePasswordAuthenticationToken usernamePasswordAuthenticationtoken = new UsernamePasswordAuthenticationToken(
						claims.getSubject(), null, simpleGrantedAuthority);
				usernamePasswordAuthenticationtoken
						.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationtoken);
			}
		}
		filterChain.doFilter(request, response);
	}

}
