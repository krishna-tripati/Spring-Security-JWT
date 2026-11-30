package SpringSecurityDemo.Service;

import SpringSecurityDemo.Dto.LoginDto;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final SecurityContextRepository securityContextRepository;  // don't use for JWT
    private final JwtService jwtService; // JWT


    public AuthService(AuthenticationManager authenticationManager, SecurityContextRepository securityContextRepository, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
       this.securityContextRepository = securityContextRepository;
        this.jwtService = jwtService;
    }


            // session based Auth service
//    public String login (LoginDto login, HttpServletRequest request, HttpServletResponse response) {
//        Authentication authentication = authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(login.getUsername(), login.getPassword())
//
//        );
//
//        SecurityContext context= SecurityContextHolder.createEmptyContext();
//        context.setAuthentication(authentication);
//        SecurityContextHolder.setContext(context);
//        securityContextRepository.saveContext(context,request,response);
//
//        return "Login Successful: " + login.getUsername();
//    }


      // JWT based Auth service

    public String login(LoginDto login){

        Authentication authentication =authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(login.getUsername(), login.getPassword()));

         //Get UserDetails from the authentication object.
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        //Generate the token.
        String token = jwtService.generateToken(userDetails);
        return token;



    }




}
