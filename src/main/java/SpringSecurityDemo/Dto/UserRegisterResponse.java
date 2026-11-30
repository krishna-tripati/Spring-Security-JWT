package SpringSecurityDemo.Dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserRegisterResponse {

    private long id;
    private String username;
    private String userRole;
}
