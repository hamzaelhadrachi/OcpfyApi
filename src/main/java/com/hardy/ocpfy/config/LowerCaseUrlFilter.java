package com.hardy.ocpfy.config;

import java.io.IOException;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class LowerCaseUrlFilter extends OncePerRequestFilter{

	@Override
	protected void doFilterInternal(HttpServletRequest request, 
									HttpServletResponse response, 
									FilterChain filterChain)
			throws ServletException, IOException {
				String uri = request.getRequestURI();
				String lowerUri = uri.toLowerCase();
				
				if(!uri.equals(lowerUri)) {
					response.sendRedirect(lowerUri);
					return;
				}
				
				filterChain.doFilter(request, response);
		
			}

}
