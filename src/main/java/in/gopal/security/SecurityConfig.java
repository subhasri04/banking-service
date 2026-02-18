package in.gopal.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {
	
	private final JwtFilter jwtFilter;

	@Bean
	public PasswordEncoder passwordEncoder() {
		
		return new BCryptPasswordEncoder();
	}

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
            		// ✅ Swagger URLs
            		.requestMatchers(
            				//"/v3/api-docs/**",
            		        "/swagger-ui/**",
            		        "/swagger-ui.html")
            		// ✅ Auth APIs
            		.permitAll()
            		.requestMatchers(HttpMethod.POST,"/api/users").permitAll()
            		.requestMatchers(HttpMethod.POST,"/api/credentials/login").permitAll()
            							
					// 🔐 Account APIs (USER / ADMIN)
					.requestMatchers("/api/accounts/**")
					.hasAnyRole("USER", "ADMIN")
					
					// 🔐 Transaction APIs (USER / ADMIN)
					.requestMatchers("/api/transactions/**")
					.hasAnyRole("USER", "ADMIN")
					
					// 🔐 Transfer APIs (USER / ADMIN)
					.requestMatchers("/api/transfers/**")
					.hasAnyRole("USER", "ADMIN")
            		
            		// 🔐 Address APIs (USER / ADMIN)
                    .requestMatchers("/api/address/**")
                    .hasAnyRole("USER", "ADMIN")

                    // 🔐 User APIs (ADMIN only)
                    .requestMatchers("/api/users/**")
                    .hasRole("ADMIN")

            		 // 🔒 All other APIs secured
            		.anyRequest().authenticated())
         // ✅ JWT = Stateless
            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            
         // ✅ JWT Filter
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
