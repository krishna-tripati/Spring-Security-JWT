package SpringSecurityDemo.Service;

import SpringSecurityDemo.Dto.*;
import SpringSecurityDemo.Entity.User;
import SpringSecurityDemo.Exception.UserNameAlreadyExists;
import SpringSecurityDemo.Exception.UserNotFoundException;
import SpringSecurityDemo.Repository.RoleRepository;
import SpringSecurityDemo.Repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository ;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;


    public UserService(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

       // Register User
    public UserRegisterResponse registerUser(UserRegister userRegister) {

        if(userRepository.existsByUsername(userRegister.getUsername())) {
            throw new UserNameAlreadyExists();
        }

        User user = new User();
        user.setUsername(userRegister.getUsername());

        // passwordEncoder encode row password in hashing and salting
        user.setPassword(passwordEncoder.encode(userRegister.getPassword()));
        user.setRole("ROLE_USER");

      return mapToRegisterResponse(userRepository.save(user));
   }

   public UserRegisterResponse mapToRegisterResponse(User user){
        UserRegisterResponse response = new UserRegisterResponse();
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setUserRole(user.getRole());
        return response;
   }


      // get all users
    public List<UserRegisterResponse> getAllUsers(){
        List<User> users = userRepository.findAll();

        return  users.stream().map(this::mapToRegisterResponse).toList();

    }

     @Transactional
    public String  updateUser(UserUpdateRequest userUpdate, String name){
       User user = userRepository.findByUsername(name).orElseThrow(()-> new UserNotFoundException(name));
        user.setRole(userUpdate.getRole());
         userRepository.save(user);
         return "Successfully updated";
    }

    // delete User
    @Transactional
     public String deleteUser(String username){
        User user = userRepository.findByUsername(username).orElseThrow(()-> new UserNotFoundException(username));
        userRepository.delete(user);
        return "Successfully deleted";
     }


     // user profile
    public ProfileResponseDto myProfile(String username){
        User user = userRepository.findByUsername(username).orElseThrow(()-> new UserNotFoundException(username));

        ProfileResponseDto profile = new ProfileResponseDto();
        profile.setUserId(user.getId());
        profile.setUserName(user.getUsername());
        profile.setRole(user.getRole());
        return profile;
    }
}
