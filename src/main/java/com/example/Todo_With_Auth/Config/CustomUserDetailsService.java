package com.example.Todo_With_Auth.Config;

import com.example.Todo_With_Auth.Entity.User;
import com.example.Todo_With_Auth.Repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private UserRepository userRepo;
    @Override
    public UserDetails loadUserByUsername(String usernameoremail) throws UsernameNotFoundException {

        User user=userRepo.findByUsernameOrEmail(usernameoremail,usernameoremail)
                .orElseThrow(()->new UsernameNotFoundException("user not found"));

        System.out.println(user.getUsername());
        System.out.println(user.getPassword());
        System.out.println(user.getEmail());
        System.out.println(user.getRoles());
//ROLE_USER right , USER wrong,or Simply add in databes with ROLE_+roles
        Set<GrantedAuthority> authorities = user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getName()))
                .collect(Collectors.toSet());
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                authorities
        );

    }
}
