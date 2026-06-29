package com.smartfood.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    private final CustomUserDetailsService userDetailsService;
    private final LoginSuccessHandler loginSuccessHandler;

    public SecurityConfig(CustomUserDetailsService userDetailsService,
                          LoginSuccessHandler loginSuccessHandler) {

        this.userDetailsService = userDetailsService;
        this.loginSuccessHandler = loginSuccessHandler;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http

                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth

                        /* =========================
                                PUBLIC
                        ========================= */

                        .requestMatchers(

                                "/",
                                "/about",
                                "/login",
                                "/register",

                                "/css/**",
                                "/js/**",
                                "/images/**"

                        ).permitAll()

                        /* =========================
                                DONOR
                        ========================= */

                        .requestMatchers(

                                "/food",
                                "/my-donations",
                                "/donor-dashboard"

                        ).hasRole("DONOR")

                        /* =========================
                                NGO
                        ========================= */

                        .requestMatchers(

                                "/available-food",
                                "/claim/**",
                                "/my-claimed-food",
                                "/food-details/**",
                                "/assign-volunteer",
                                "/ngo-dashboard"

                        ).hasRole("NGO")

                        /* =========================
                                VOLUNTEER
                        ========================= */

                        .requestMatchers(

                                "/volunteer-dashboard",
                                "/pickup/**",
                                "/deliver/**"

                        ).hasRole("VOLUNTEER")

                        /* =========================
                                ADMIN
                        ========================= */

                        .requestMatchers(

                                "/admin-dashboard"

                        ).hasRole("ADMIN")

                        .anyRequest().authenticated()

                )

                .formLogin(form -> form

                        .loginPage("/login")

                        .usernameParameter("email")

                        .passwordParameter("password")

                        .successHandler(loginSuccessHandler)

                        .failureUrl("/login?error")

                        .permitAll()

                )

                .logout(logout -> logout

                        .logoutSuccessUrl("/login?logout")

                        .permitAll()

                );

        return http.build();

    }

    @Bean
    public UserDetailsService userDetailsService() {

        return userDetailsService;

    }

    @Bean
    public AuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(userDetailsService);

        provider.setPasswordEncoder(passwordEncoder());

        return provider;

    }

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();

    }

}