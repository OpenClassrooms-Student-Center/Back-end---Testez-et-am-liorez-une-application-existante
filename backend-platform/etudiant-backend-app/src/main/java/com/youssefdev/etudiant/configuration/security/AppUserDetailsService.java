package com.youssefdev.etudiant.configuration.security;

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

    public AppUserDetailsService(DemoUserProperties demoUserProperties) {
        this.login = demoUserProperties.getLogin();
        this.password = demoUserProperties.getPassword();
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

