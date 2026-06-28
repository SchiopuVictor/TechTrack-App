package com.techtrack.filters;

import com.techtrack.entity.Angajat;
import com.techtrack.exception.AngajatNotFoundException;
import com.techtrack.repository.AngajatRepository;
import com.techtrack.services.Jwt;
import com.techtrack.services.JwtServices;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@AllArgsConstructor
public class JwtAuthentificationFilter extends OncePerRequestFilter {
    private final JwtServices jwtServices;
    private final AngajatRepository angajatRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || authHeader.isBlank()) {
            filterChain.doFilter(request, response);
            return;
        }

        if (!authHeader.startsWith("Bearer ")) {
            authHeader = "Bearer " + authHeader;
        }

        String token = authHeader.replace("Bearer ", "");

        Jwt jwt = jwtServices.parseToken(token);

        if (jwt == null || jwt.isExpired()) {
            filterChain.doFilter(request, response);
            return;
        }

        Angajat angajat = angajatRepository.findById(jwt.getAngajatId(token))
                .orElseThrow(AngajatNotFoundException::new);
        String angajatToken = angajat.getToken();

        if(angajatToken.equals(token)){
            filterChain.doFilter(request,response);
            return;
        }

        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                jwt.getAngajatId(token),
                null,
                List.of(new SimpleGrantedAuthority("ROLE_" + jwt.getAgajatFunctie(token).name())));
        authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

        SecurityContextHolder.getContext().setAuthentication(authentication);
        filterChain.doFilter(request, response);

    }
}
