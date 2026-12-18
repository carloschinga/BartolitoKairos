package com.ejemplo.jwtlogin.core.filter;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import com.ejemplo.jwtlogin.config.SecurityUtil;
import com.ejemplo.jwtlogin.core.audit.UserSesion;
import com.ejemplo.jwtlogin.core.exception.UnauthorizedException;
import com.ejemplo.jwtlogin.dto.GenericUtil;
import com.ejemplo.jwtlogin.dto.model.auth.AutorizacionResponse;

import io.jsonwebtoken.ExpiredJwtException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	@Autowired
	private UserDetailsService userDetailsService;

	@Autowired
	private JwtTokenUtil jwtTokenUtil;
	@Autowired
	private UserSesion usersion;

	@Autowired
	private JwtUtil jwtUtil;

	@Override
	protected void doFilterInternal(
			HttpServletRequest request,
			HttpServletResponse response,
			FilterChain filterChain
	) throws ServletException, IOException {

		final String authHeader = request.getHeader("Authorization");

		if (authHeader == null || !authHeader.startsWith("Bearer ")) {
			response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			response.getWriter().write("Token no proporcionado");
			return;
		}

		String token = authHeader.substring(7);

		// Validar y obtener claims en una sola operación
		Claims claims = jwtUtil.parse(token);

		if (claims == null) {
			response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			response.getWriter().write("Token inválido o expirado");
			return;
		}

		// Extraer usuario
		String username = claims.get("usuario", String.class);

		if (username == null || username.trim().isEmpty()) {
			username = claims.getSubject();
		}

		if (username == null || username.trim().isEmpty()) {
			response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			response.getWriter().write("Token sin usuario válido");
			return;
		}

		UsernamePasswordAuthenticationToken authToken =
				new UsernamePasswordAuthenticationToken(
						username,
						null,
						new ArrayList<>()
				);

		SecurityContextHolder.getContext().setAuthentication(authToken);

		filterChain.doFilter(request, response);
	}
}