package SpringSecurityDemo.Service;

import SpringSecurityDemo.Dto.RoleRequestDto;
import SpringSecurityDemo.Entity.Role;
import SpringSecurityDemo.Repository.RoleRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public Role addRole(RoleRequestDto role){
         Role roles=new Role();
         roles.setName(role.getName());
         roleRepository.save(roles);
         return roles;
    }


    // get all roles
    public List<Role> getAllRoles(){
        List<Role> roles=roleRepository.findAll();
        return roles;
    }
}
