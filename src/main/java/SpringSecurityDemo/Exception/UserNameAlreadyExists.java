package SpringSecurityDemo.Exception;

public class UserNameAlreadyExists extends RuntimeException{

     public   UserNameAlreadyExists( ){
          super("UserName Already Exists");
      }

}
