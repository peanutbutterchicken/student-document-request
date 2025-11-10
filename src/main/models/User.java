
package main.models;

public class User {
    private int ID;
    private int roleID = 4; // requester
    private String firstname, lastname, middlename, email, password, passwordHash, OTP, rolename;
    private String status;
    private int statusId = 1; // default value = "Active"
    
    public User(String email, String password){
        this.email = email;
        this.password = password;
    }
    
    public User(){}
    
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

    public String getRolename() {
        return rolename;
    }

    public void setRolename(String rolename) {
        this.rolename = rolename;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getStatusId() {
        return statusId;
    }

    public void setStatusId(int statusId) {
        this.statusId = statusId;
    }
    
    @Override
    public String toString() {
        return lastname;  // this is what will show in the JComboBox
    }
    
}
