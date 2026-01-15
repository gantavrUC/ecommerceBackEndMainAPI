package com.ecommerce.security;

import com.ecommerce.entity.User;
import com.ecommerce.repository.UserRepository;

import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        User user = userRepository
                .findByUsernameAndDeletedFalse(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found")
                );

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole().name())
                .build();
    }
}




//
//
//Client → /login
//→ AuthenticationManager
//  → UserDetailsService
//    → password verified
//      → JWT generated
//        → client stores token
//
//
//
//
//
//
//















//Takes username from login/JWT
//
//Loads user from database
//
//Verifies user exists and is not deleted
//
//Converts DB user → Security user
//
//Hands control back to Spring Security