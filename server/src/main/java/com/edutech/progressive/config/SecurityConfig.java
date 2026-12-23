package com.edutech.progressive.config;
 
import com.edutech.progressive.jwt.JwtRequestFilter;
import com.edutech.progressive.service.impl.UserLoginServiceImpl;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
 
@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {
 
    @Autowired
    private UserLoginServiceImpl userLoginServiceImpl;
 
    @Autowired
    private PasswordEncoder passwordEncoder;
 
    @Autowired
    private JwtRequestFilter jwtRequestFilter;
 
    @Override
    protected void configure(AuthenticationManagerBuilder auth)
            throws Exception {
 
        auth.userDetailsService(userLoginServiceImpl)
                .passwordEncoder(passwordEncoder);
    }
 
    @Override
    protected void configure(HttpSecurity http)
            throws Exception {
 
        http.csrf().disable()
            .cors()
            .and()
            .sessionManagement()
            .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            .and()
            .authorizeRequests()
 
            // Login and registration
            .antMatchers(HttpMethod.POST, "/auth/register", "/auth/login")
    .permitAll()
 
.antMatchers(HttpMethod.GET, "/auth/user/**")
    .hasAnyRole("PATIENT", "DOCTOR")
 
            // Doctor permissions
            .antMatchers(HttpMethod.POST, "/doctor")
                .hasRole("DOCTOR")
 
            .antMatchers(HttpMethod.POST, "/patient")
                .hasRole("DOCTOR")
 
            .antMatchers(HttpMethod.POST, "/clinic")
                .hasRole("DOCTOR")
 
            .antMatchers(HttpMethod.PUT, "/clinic/**")
                .hasRole("DOCTOR")
 
            .antMatchers(HttpMethod.DELETE, "/clinic/**")
                .hasRole("DOCTOR")
 
            .antMatchers(HttpMethod.GET, "/patient")
                .hasRole("DOCTOR")
 
            .antMatchers(HttpMethod.GET, "/appointment/clinic/**")
                .hasRole("DOCTOR")
 
            // Patient permissions
            .antMatchers(HttpMethod.POST, "/appointment")
                .hasRole("PATIENT")
 
            .antMatchers(HttpMethod.PUT, "/appointment/**")
                .hasRole("PATIENT")
 
            // Both roles can view doctors and clinics
            .antMatchers(HttpMethod.GET, "/doctor/**")
                .hasAnyRole("PATIENT", "DOCTOR")
 
            .antMatchers(HttpMethod.GET, "/clinic/**")
                .hasAnyRole("PATIENT", "DOCTOR")
 
            // Remaining endpoints require either role
            .anyRequest()
                .hasAnyRole("PATIENT", "DOCTOR")
 
            .and()
            .addFilterBefore(
                jwtRequestFilter,
                UsernamePasswordAuthenticationFilter.class
            );
    }
 
    @Bean
    @Override
    public AuthenticationManager authenticationManagerBean()
            throws Exception {
 
        return super.authenticationManagerBean();
    }
}