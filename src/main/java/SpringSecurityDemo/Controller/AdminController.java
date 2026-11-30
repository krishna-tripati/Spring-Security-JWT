package SpringSecurityDemo.Controller;

import SpringSecurityDemo.Dto.RoleRequestDto;
import SpringSecurityDemo.Dto.UserRegisterResponse;
import SpringSecurityDemo.Dto.UserUpdateRequest;
import SpringSecurityDemo.Entity.Role;
import SpringSecurityDemo.Service.UserService;
import SpringSecurityDemo.Service.RoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final RoleService roleService;
    private final UserService userService;

    public AdminController(RoleService roleService, UserService userService) {
        this.roleService = roleService;
        this.userService = userService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/home")
    public ResponseEntity<String> adminHome(){
        return ResponseEntity.ok("admin home --> only admin can see!");
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/role")
   public ResponseEntity<Role> addRole(@RequestBody RoleRequestDto role){
       Role addRole= roleService.addRole(role);
       return ResponseEntity.ok(addRole);
   }

    @PreAuthorize("hasRole('ADMIN')")
   @GetMapping("/roles")
   public ResponseEntity<List<Role>> getAllRoles(){
        List<Role> getAllRoles= roleService.getAllRoles();
        return ResponseEntity.ok(getAllRoles);
   }


   // get all users
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/allusers")
   public ResponseEntity<List<UserRegisterResponse>> getAllUsers(){
       List<UserRegisterResponse> getAllUsers = userService.getAllUsers();
       return ResponseEntity.ok(getAllUsers);
   }

   // update user role
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/update/{name}")
    public ResponseEntity<String> updateUser(@RequestBody UserUpdateRequest  updateRequest,  @PathVariable ("name") String name){
        String msg= userService.updateUser(updateRequest,name);
        return ResponseEntity.ok(msg);
    }

    // Delete User
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/delete/{name}")
    public ResponseEntity<String> deleteUser(@PathVariable ("name") String name){
        String msg= userService.deleteUser(name);
        return ResponseEntity.ok(msg);
    }


}
