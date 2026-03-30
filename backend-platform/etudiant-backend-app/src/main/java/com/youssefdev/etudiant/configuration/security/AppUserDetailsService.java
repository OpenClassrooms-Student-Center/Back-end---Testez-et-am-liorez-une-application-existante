package com.youssefdev.etudiant.configuration.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppUserDetailsService implements UserDetailsService {

    private final String login;
    private final String password;

    public AppUserDetailsService(@Value("${app.auth.demo-user.login:demo}") String login,
                                 @Value("${app.auth.demo-user.password:demo123}") String password) {
        this.login = login;
        this.password = password;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if (!login.equals(username)) {
            throw new UsernameNotFoundException("User not found: " + username);
        }
        return User.withUsername(login)
                .password(password)
                .authorities(List.of())
                .build();
    }
}

