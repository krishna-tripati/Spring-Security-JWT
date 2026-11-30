package SpringSecurityDemo.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;


@Getter
@Setter
@NoArgsConstructor
@Entity
public class User {

     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
     @Column(nullable = false, unique = true)
    private String username;
     @Column(nullable = false)
    private String password;
    private String role;


  //   private boolean enabled;

//     @ManyToMany
//     @JoinTable(
//             name="user_roles",
//             joinColumns = @JoinColumn(name = "user_id"),
//             inverseJoinColumns = @JoinColumn(name = "role_id")
//     )


}
