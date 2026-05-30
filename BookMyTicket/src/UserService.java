import java.util.HashMap;
import java.util.Map;
public class UserService {
        private Map<String,User> userMap=new HashMap<>();

        private User currentuser=null;

        public boolean registerUser(String username,String password,String fullName,String contact ){
            if(userMap.containsKey(username)){
                System.out.println("username already exists.");
                return false;
            }
            User user = new User(username,password,fullName,contact);
            userMap.put(username,user);
            System.out.println("Registration Successful.");
            return true;
        }
        public boolean userLogin(String username,String pass){
            if(!userMap.containsKey(username)){
                System.out.println("No user found");
                return false;}
           User user=userMap.get(username);

            if(user.getPassword().equals(pass)){
                System.out.println("Welcome USer: "+user.getFullname());
                currentuser=user;
                return true;
            }else{
                System.out.println("wrong pass");
                return false;
            }


        }
        public void logout(){
            if (currentuser!=null){
                 System.out.println("Logging out "+ currentuser.getFullname());
                 currentuser=null;
            }
        }

    public void setCurrentuser(User currentuser) {
        this.currentuser = currentuser;
    }

    public User getCurrentuser() {
        return currentuser;
    }

    public boolean isLoggedIn(){
            if(currentuser!=null){return true;}
            return false;
    }

}
