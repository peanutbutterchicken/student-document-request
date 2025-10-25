
package main.models;

/**
 *
 * @author markj
 */

public class User {
    private int ID;
    private int roleID = 4; // requester
    private String firstname, lastname, middlename, email, password, passwordHash, OTP;
    
    public User(String email, String password){
        this.email = email;
        this.password = password;
    }
    
    private static User currentUser;
    
    public static User getCurrentUser(){
        return currentUser;
    }
    public static void setCurrentUser(User user){
        currentUser = user;
    }
    public int getId() {
        return ID;
    }
    
    public void setId(int ID) {
        this.ID = ID;
    }

    public int getRoleId() {
        return roleID;
    }

    public void setRoleId(int roleID) {
        this.roleID = roleID;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getMiddlename() {
        return middlename;
    }

    public void setMiddlename(String middlename) {
        this.middlename = middlename;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    public void setPassword(String password){
        this.password = password;
    }
    
    public String getPassword(){
        return password;
    }
    
    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }  
    
    public String getOTP(){
        return OTP;
    }
    
    public void setOTP(String OTP){
        this.OTP = OTP;
    }
}
