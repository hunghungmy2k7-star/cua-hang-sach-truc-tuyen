package com.cuahangsach;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class BaoMat {

    @Bean
    public SecurityFilterChain boLoc(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(quyen -> quyen
                .requestMatchers("/quan-ly/**").authenticated()
                .anyRequest().permitAll());
        http.formLogin(Customizer.withDefaults());
        http.logout(thoat -> thoat.logoutSuccessUrl("/sach"));
        return http.build();
    }
}