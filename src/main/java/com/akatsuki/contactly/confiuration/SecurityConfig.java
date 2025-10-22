package com.akatsuki.contactly.confiuration;

import com.akatsuki.contactly.impl.UserDetailsServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    @Autowired
    private AuthFailourHandler authFailourHandler;

    @Autowired
    private OAuthAuthenticationSuccessHandler successHandler;

    @Bean
    public AuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http.
                authorizeHttpRequests(authorize->{
                    authorize.requestMatchers("/home/**","/services/**","/contact/**","/user/**","/api/**").authenticated()
                            .anyRequest().permitAll();

                })
                .csrf(AbstractHttpConfigurer::disable)
                .formLogin(formLogin-> formLogin.loginPage("/login")
                        .loginProcessingUrl("/authenticate")
                        .defaultSuccessUrl("/user/dashboard", true)
                        .usernameParameter("email")
                        .passwordParameter("password")
                        .failureHandler(authFailourHandler)
                )
                .logout(logout-> logout.logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout=true"))
                .oauth2Login(oauth->oauth.loginPage("/login")
                        .successHandler(successHandler)
                        );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
