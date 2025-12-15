package com.techtrack.config;

import com.techtrack.entity.Angajat;
import com.techtrack.exception.AngajatNotFoundException;
import com.techtrack.repository.AngajatRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@AllArgsConstructor
public class UserServices implements UserDetailsService {
    private final AngajatRepository angajatRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Angajat angajat = angajatRepository.findByEmail(email).orElseThrow(
                AngajatNotFoundException::new);
        return new User(angajat.getEmail(),angajat.getPassword(), Collections.emptyList());
    }
}
