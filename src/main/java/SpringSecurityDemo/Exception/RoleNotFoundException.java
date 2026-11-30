package SpringSecurityDemo.Exception;

public class RoleNotFoundException extends RuntimeException{

     public  RoleNotFoundException(){
         super("Role Not Found");
     }



}
