package com.main.config;

import java.io.IOException;
import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JwtTokenValidator extends OncePerRequestFilter {

	@Override
	protected void doFilterInternal(HttpServletRequest request,
	                                HttpServletResponse response,
	                                FilterChain filterChain)
	        throws ServletException, IOException {

	    String header = request.getHeader(JwtConstant.JWT_HEADER);

	    if (header != null && header.startsWith("Bearer ")) {

	        String jwt = header.substring(7);

	        try {
	            SecretKey key = Keys.hmacShaKeyFor(JwtConstant.KEY.getBytes());

	            Claims claims = Jwts.parserBuilder()
	                    .setSigningKey(key)
	                    .build()
	                    .parseClaimsJws(jwt)
	                    .getBody();

	            String email = String.valueOf(claims.get("email"));

	            Authentication authentication =
	                    new UsernamePasswordAuthenticationToken(
	                            email,
	                            null,
	                            AuthorityUtils.NO_AUTHORITIES   // ✅ Correct
	                    );

	            SecurityContextHolder.getContext().setAuthentication(authentication);

	        } catch (Exception e) {
	            throw new BadCredentialsException("invalid token");
	        }
	    }

	    filterChain.doFilter(request, response);
	}

	

}
