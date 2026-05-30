public class User {
    private String username;
    private String password;
    private String fullname;
    private String phonenumber;

    public User(String username, String password, String fullname, String phonenumber) {
        this.username = username;
        this.password = password;
        this.fullname = fullname;
        this.phonenumber = phonenumber;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getFullname() {
        return fullname;
    }

    public String getPhonenumber() {
        return phonenumber;
    }
    @Override
    public String toString(){
        return "Name= "+ fullname + "Username:"+username;
    }

}
