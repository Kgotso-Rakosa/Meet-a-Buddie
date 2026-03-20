
package service_businesslogic;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import model_enetityclasses.User;
import model_enetityclasses.User.AccountType;

/**
 * This class handles Account /User operations
 * @author KGOTSO
 */
public class UserService {
    
    //instance variables.
    private List<User> users=new ArrayList<>();
    private int idCounter = 1;
    
    
    
    //register new User and store them.
    public void registerUser(String username,String email,
                             String password,AccountType accountType,
                             String profilePictureFilePath,String bio,
                             LocalDateTime dateJoined
                             ){
        
        /*VALIDATION:not null or empty
        Ensure input (username, email, password,account Type) are filled(!null) or empty
        if empty return message or throw new illegalException
        */
        if(username==null || username.isEmpty() || email == null ||
           email.isEmpty() || password == null || password.isEmpty() ||
           accountType==null ){
            //throw exception
            throw new IllegalArgumentException("Username,Password,Email, Account type fields must be filled.");
        }
        
        /* 1
        VALIDATION: password length
        The password must be 8 characters long
        */
        if(password.length() != 8){
            throw new IllegalArgumentException("Password must be 8 characters long.");
        }

        
        /* 2
        VALIDATION: DUPLICATES
            check whether the email has been already used.
            Use the for each loop to check the email of each User object.
        */
        for(User user:this.users){
            if(user.getEmail().equalsIgnoreCase(email)){
                throw new IllegalArgumentException("This email address already exists");
            }
        }
        
        /* 3
        CREATE a user
        idCounter will increment by one for each new User.
        */
        User newUser = new User(idCounter++, username, email, password, accountType, profilePictureFilePath, bio,LocalDateTime.now() );

        //save newUser to users List
        users.add(newUser);
        
        //Display successful login message
        System.out.println(newUser.getUsername()+ " has been successfully register.");
        

    }
    
    //login user
    public void loginUser(){
        
    }
    
    //update Profile
    public void updateProfile(){
        
    }
    
    //return user profile
    public User getUserProfile(){
        return null;
    }
    
}
