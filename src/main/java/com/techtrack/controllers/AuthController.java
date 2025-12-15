package com.techtrack.controllers;

import com.techtrack.dtos.AngajatDto;
import com.techtrack.dtos.JwtResponse;
import com.techtrack.dtos.LoginRequest;
import com.techtrack.services.AuthServices;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/auth")
@RestController
@AllArgsConstructor
public class AuthController {
    private final AuthServices authServices;

    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@Valid @RequestBody LoginRequest request, HttpServletResponse response) {
       return ResponseEntity.ok(authServices.login(request,response));
    }

    @PostMapping("/refresh")
    public ResponseEntity<JwtResponse> refreshToken(@CookieValue(value = "refreshToken") String refresh) {
      return ResponseEntity.ok(authServices.refreshToken(refresh));
    }

//    @GetMapping("/me")
//    public ResponseEntity<AngajatDto> getMe() {
//        return ResponseEntity.ok(authServices.getMe());
//    }
}
