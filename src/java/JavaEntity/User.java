package JavaEntity;

import java.*;


public class User {
    private String name;
    private String UserEmail;
    private String UserPassword;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUserEmail() {
        return UserEmail;
    }

    public void setUserEmail(String UserId) {
        this.UserEmail = UserEmail;
    }

    public String getUserPassword() {
        return UserPassword;
    }

    public void setUserPassword(String UserPassword) {
        this.UserPassword = UserPassword;
    }

    public User(String name, String UserEmail, String UserPassword) {
        this.name = name;
        this.UserEmail = UserEmail;
        this.UserPassword = UserPassword;
    }

    public User(String UserEmail, String UserPassword) {
        this.UserEmail = UserEmail;
        this.UserPassword = UserPassword;
    }
    
    
}
