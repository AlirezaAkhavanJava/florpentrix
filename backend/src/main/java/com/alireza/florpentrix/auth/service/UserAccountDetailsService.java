package com.alireza.florpentrix.auth.service;

import com.alireza.florpentrix.auth.repository.UserRepository;
import com.alireza.florpentrix.auth.entity.UserAccount;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserAccountDetailsService implements UserDetailsService {

    private final UserRepository repository;

    @Override
    public @NonNull UserDetails loadUserByUsername(@NonNull String email) throws UsernameNotFoundException {
        UserAccount userAccount = repository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException(email));
        return new AppUserUserDetails(userAccount);
    }
}
