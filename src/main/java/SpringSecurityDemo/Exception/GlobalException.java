package SpringSecurityDemo.Exception;


import SpringSecurityDemo.Entity.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalException {

     @ExceptionHandler(UserNameAlreadyExists.class)
    public ResponseEntity<String> handleUserAreadyExists(UserNameAlreadyExists ex){
         return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
     }

     @ExceptionHandler(RoleNotFoundException.class)
    public ResponseEntity<String> handleRoleNotFount(RoleNotFoundException ex){
         return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());

    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<String> handleUserNotFound(UserNotFoundException ex){
         return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.toString());
    }



}
