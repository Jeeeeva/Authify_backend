package com.authifyapp.authify.Service.Service;

import com.authifyapp.authify.Entity.UserEntity;
import com.authifyapp.authify.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class AppUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
         UserEntity existing = userRepository.findByEmail(email)
                 .orElseThrow(()-> new UsernameNotFoundException("Email not found for this email :"+email));
         return new User(existing.getEmail(), existing.getPassword(), new ArrayList<>());
    }
}
