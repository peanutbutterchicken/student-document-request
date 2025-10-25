
package main.controller;

import main.models.User;
import DAO.UserDAO;
import auth.org.mindrot.jbcrypt.BCrypt;
/**
 *
 * @author markj
 */
public class LogInController {
    
    UserDAO userDAO = new UserDAO();
    
    public String CheckLoginCredentials(User user){

        if(!userDAO.isExistingEmail(user.getEmail())){
            return "No Registered Email";
        }
        // Check plaintext input password from user if it matches with retrieved hashed password from DB.
        boolean result = BCrypt.checkpw(String.valueOf(user.getPassword()), userDAO.getDBPasswordHash(user.getEmail()));

        if(!result){
            return "Incorrect username or password";
        }
        return "SUCCESS";
    }
    
    public String UserFieldValidation(User user){
        if(user.getEmail().isEmpty() || user.getPassword().isEmpty()){    // Verify input on fields before database query
            return "EMPTY";
        }
        if(!EmailServiceController.isEmailValid(user.getEmail())){   // checks email validity before using database.
            return "INVALID EMAIL";
        }
        String result = CheckLoginCredentials(user);    // Check input fields validity on the database
        if(result == "SUCCESS"){
            return "SUCCESS";
        }
        return result;
    }
    
    public void LogInUser(User user){
        userDAO.LoginUser(user);
        User.setCurrentUser(user);
    }
    
    public int getRole(User user){
        return user.getRoleId();
    }
}
