package com.techtrack.services;

import com.techtrack.config.JwtConfig;
import com.techtrack.dtos.JwtResponse;
import com.techtrack.dtos.LoginRequest;
import com.techtrack.entity.Angajat;
import com.techtrack.repository.AngajatRepository;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthServices {
    private final AngajatRepository angajatRepository;
    private final JwtServices jwtServices;
    private final AuthenticationManager authenticationManager;
    private final JwtConfig jwtConfig;


    public JwtResponse login(LoginRequest request, HttpServletResponse response) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(), request.getPassword()));

        Angajat user = angajatRepository.findByEmail(request.getEmail()).orElseThrow();
        String accessToken = jwtServices.generateAccessToken(user).toString();
        String refreshToken = jwtServices.generateRefreshToken(user).toString();
        user.setToken(accessToken);
        angajatRepository.save(user);
        Cookie jwtCookie = new Cookie("refreshToken", refreshToken);
        jwtCookie.setHttpOnly(true);
        jwtCookie.setPath("/auth/refresh");
        jwtCookie.setMaxAge(jwtConfig.getExpirationRefreshTokenTime());
        jwtCookie.setSecure(true);
        response.addCookie(jwtCookie);

        return new JwtResponse(accessToken, user.getNume(), user.getEmail());
    }

    public JwtResponse refreshToken(String refresh) {
        Jwt jwt = jwtServices.parseToken(refresh);
        if (jwt == null || jwt.isExpired()) {
            throw new RuntimeException("Token is expired");
        }
        Long userId = jwt.getAngajatId(refresh);
        Angajat user = angajatRepository.findById(userId).orElseThrow();
        String accessToken = jwtServices.generateAccessToken(user).toString();
        user.setToken(accessToken);
        angajatRepository.save(user);
        return new JwtResponse(accessToken, user.getNume(), user.getEmail());
    }


}
