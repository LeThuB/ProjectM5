package projectM5.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor

public class SecurityConfig {

    private final JwtFilterChain jwtFilterChain;
    private final JwtEntryPoint jwtEntryPoint;
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception{
        return configuration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain (HttpSecurity httpSecurity)throws Exception{
        httpSecurity
                .csrf(csrf -> csrf.disable())
                .sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth->auth
                        .requestMatchers("/api.myservice.com/v1/auth/**").permitAll()
                        .requestMatchers("/api.myservice.com/v1/products/**").permitAll()
                        .requestMatchers("/api.myservice.com/v1/user/**").hasRole("USER")
                        .requestMatchers("/api.myservice.com/v1/admim/**").hasRole("ADMIN"))

                .exceptionHandling(ex->ex
                        .authenticationEntryPoint(jwtEntryPoint)
                        .accessDeniedHandler(jwtEntryPoint))
                .addFilterBefore(jwtFilterChain, UsernamePasswordAuthenticationFilter.class);
        return httpSecurity.build();

}
}
