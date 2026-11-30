package SpringSecurityDemo.Configuration;

import SpringSecurityDemo.Service.CustomerUserDetailsService;
import SpringSecurityDemo.Service.JwtService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.Customizer;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;

@Configuration
@EnableMethodSecurity
public class SecurityConfiguration  {

    JwtAuthenticationFilter jwtAuthenticationFilter; //jwt

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    //Authentication manager
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration)
                         throws Exception {
        return configuration.getAuthenticationManager();
    }

    // Security Context --> session based
    @Bean
    public SecurityContextRepository securityContextRepository() { //only session based
        return new HttpSessionSecurityContextRepository();
    }

          //session based
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http,
//                   SecurityContextRepository securityContextRepository) throws Exception {
//
//        http
//            .csrf(csrf -> csrf.disable())
//
//            .securityContext(context -> context.securityContextRepository(securityContextRepository)) //session based login
//
//              .authorizeHttpRequests(auth -> auth
//                       .requestMatchers("/user/home", "/user/register", "/user/login").permitAll()
//                       .requestMatchers("/admin/**").hasRole("ADMIN")
//                      .requestMatchers("/user/**").hasRole("USER")
//                        .anyRequest().authenticated()
//                )
//                // .httpBasic(Customizer.withDefaults());  //This is HTTP Basic Authentication. It authenticates each request using the credentials supplied with that request. It doesn't provide the normal login-session experience
//                .logout(logout-> logout
//                        .logoutUrl("/logout")
//                        .invalidateHttpSession(true)
//                        .clearAuthentication(true)
//                        .deleteCookies("JSESSIONID")
//                        .logoutSuccessHandler((request, response, authentication) -> {
//                            response.setStatus(HttpServletResponse.SC_OK);
//                        })
//
//                );
//
//        return http.build();
//    }


    //jwt based
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtService jwtService,
                        CustomerUserDetailsService customerUserDetailsService) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))  // JWT

                .addFilterBefore(new JwtAuthenticationFilter(jwtService, customerUserDetailsService),
                        UsernamePasswordAuthenticationFilter.class)


                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/user/home", "/user/register", "/user/login").permitAll()
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/user/**").hasRole("USER")
                        .anyRequest().authenticated()
                );

        return http.build();
    }


}
