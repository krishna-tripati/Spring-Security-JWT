package SpringSecurityDemo.Controller;


import SpringSecurityDemo.Dto.LoginDto;
import SpringSecurityDemo.Dto.ProfileResponseDto;
import SpringSecurityDemo.Dto.UserRegister;
import SpringSecurityDemo.Dto.UserRegisterResponse;
import SpringSecurityDemo.Service.AuthService;
import SpringSecurityDemo.Service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;
    private final AuthService authService;

    public UserController(UserService userService, AuthService authService) {
        this.userService = userService;
        this.authService = authService;
    }


    // User - home page
     @GetMapping("/home")
    public ResponseEntity<String> homePage(){
        return ResponseEntity.ok("User Home --> only user can see using login !");
    }

    // User Register
    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponse> userRegister(@RequestBody UserRegister userRegister){
        UserRegisterResponse userRegisterResponse = userService.registerUser(userRegister);
        return ResponseEntity.ok(userRegisterResponse);
    }

    // user view profile / details
    @GetMapping("/profile")
    public ResponseEntity<ProfileResponseDto> myProfile(@AuthenticationPrincipal UserDetails userDetails){

        ProfileResponseDto profile= userService.myProfile(userDetails.getUsername());
        return ResponseEntity.ok(profile);
    }


    // login --> session based
//    @PostMapping("/login")
//    public ResponseEntity<String> login(@RequestBody LoginDto login,
//                                        HttpServletRequest request, HttpServletResponse response){
//
//      return ResponseEntity.ok(authService.login(login,request,response));
//
//    }

    @PostMapping("/login")
   public ResponseEntity<String> login(@RequestBody LoginDto login){

      return ResponseEntity.ok(authService.login(login));

   }


}
