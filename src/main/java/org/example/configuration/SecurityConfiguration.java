package org.example.configuration;

import org.example.model.User;
import org.example.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/h2-console/**").permitAll()
                        .requestMatchers("/api/books/**").authenticated()
                        .requestMatchers("/").permitAll()
                        .requestMatchers("/api/oauth2-debug/**").authenticated()
                        .anyRequest().authenticated()
                )
                .headers(headers -> headers.frameOptions(frame -> frame.disable()))
                .oauth2Login(oauth2 -> oauth2
                        .defaultSuccessUrl("/api/books", true)
                        .failureUrl("/error")
                );
        return httpSecurity.build();
    }

    /*@Bean
    public CommandLineRunner loadUsers(UserService userService) {
        return args -> {
                userService.saveUser(new User(null, "jan", "pass1", "jank@example.pl", User.Role.USER));
                userService.saveUser(new User(null, "anna", "pass2", "annan@example.pl", User.Role.USER));
                userService.saveUser(new User(null, "piotr", "pass3", "piotrz@example.pl", User.Role.USER));
                userService.saveUser(new User(null, "maria", "pass4", "mariaw@example.pl", User.Role.ADMIN));
                userService.saveUser(new User(null, "tomasz", "pass5", "tomaszw@example.pl", User.Role.MODERATOR));
        };
    }*/
}
