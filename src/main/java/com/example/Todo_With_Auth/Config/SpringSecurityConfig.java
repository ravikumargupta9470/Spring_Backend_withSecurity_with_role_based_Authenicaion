package com.example.Todo_With_Auth.Config;


import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
@AllArgsConstructor
public class SpringSecurityConfig {

    private UserDetailsService userDetailsService;

@Bean
    public static PasswordEncoder passwordEncoder()
    {
        return new BCryptPasswordEncoder();
    }
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> {
                    auth.requestMatchers("/auth/**").permitAll();

//                    auth.requestMatchers(HttpMethod.GET,"/**").hasAnyRole("admin","user");
//                    auth.requestMatchers(HttpMethod.GET,"/**").permitAll();

                    auth.anyRequest().authenticated();
                } ).httpBasic(Customizer.withDefaults());

        return http.build();
    }
 @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }
//@Bean
//public UserDetailsService userDetailsService()
//{
//
//    UserDetails ravi= User.builder()
//            .username("ravi")
//            .password(passwordEncoder().encode("password"))
//            .roles("user").build();
//    UserDetails admin=User.builder()
//            .username("admin")
//            .password(passwordEncoder().encode("admin"))
//            .roles("admin")
//            .build();
//
//    return new InMemoryUserDetailsManager(ravi,admin);
//}
}
