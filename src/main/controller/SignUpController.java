//
package main.controller;

import auth.org.mindrot.jbcrypt.BCrypt;
import java.util.Random;

import main.models.User;
import DAO.UserDAO;

/**
 *
 * @author markj
 */
public class SignUpController {
    
    UserDAO userDAO = new UserDAO();
    
    // fields valdiator
    public boolean isFieldsEmpty(String fname, String lname, String mname, String email, char[]pw, char[]confirmpw){
        if(fname.isEmpty() || lname.isEmpty() || mname.isEmpty() || email.isEmpty() || String.valueOf(pw).isEmpty() || String.valueOf(confirmpw).isEmpty()){
            return true;
        }
        return false;
    }
    
    public boolean isValidName(String fname, String lname, String mname){
        String name = fname + mname + lname;
        return name.matches("^[A-Za-zÀ-ÿ'\\-\\s]{2,50}$");
    }
    
    public boolean isPasswordValid(char[] pw){
        return String.valueOf(pw).matches("^(?=.{8,}$)(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*()_\\-+=\\[\\]{};:'\"\\\\|,.<>\\/?])(?!.*\\s).+$");
    }
    
    public boolean isPasswordMismatch(char[] pw, char[] confirmpw){        
        if(String.valueOf(pw) == null ? String.valueOf(confirmpw) != null : !String.valueOf(pw).equals(String.valueOf(confirmpw))){
            return true;
        }
        return false;
    }
    
    public boolean isPasswordLenghtShort(char[] pw, char[]confirmpw){
        if(pw.length < 8 || confirmpw.length < 8){
            return true;
        }
        return false;
    }
    
    public String HashPassword(String pw){
        String hashed = BCrypt.hashpw(pw, BCrypt.gensalt(12)); // password hash using jBCrypt
        return hashed;
    }
    
    public void registerUser(User user){
        String hashed = HashPassword(user.getCurrentUser().getPassword());
        User.getCurrentUser().setPasswordHash(hashed);
        
        userDAO.registerUser(user);
    }
    
    // email service
    Random random = new Random();

    public String generateOTP(){
        int OTP = random.nextInt(9999);
        System.out.println(OTP);
        return String.format("%04d", OTP);
    }
    
    public void initiateEmailVerification(){
        String otp = generateOTP();
        User.getCurrentUser().setOTP(otp);
        EmailServiceController emailService = new EmailServiceController();
        emailService.sendEmail(otp);
    }
    
    public boolean isOTPVerified(String inputOTP){ // Register user upon OTP verification
        if(inputOTP.equals(User.getCurrentUser().getOTP())){
            return true;
        }
        return false;
    }
}
