package service_businesslogic;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import model_enetityclasses.User;
import model_enetityclasses.User.AccountType;

/**
 * This class handles Account /User operations
 *
 * @author KGOTSO
 */
public class UserService {

    //instance variables.
    private List<User> users = new ArrayList<>();
    private int idCounter = 1;
 
    //register new User and store them.
    /**
     * User object return type method.
     * it validates user input and throws an illegalAgruementException 
     * Ensures the password requires 8 chars 
     * Checks if email already exists 
     * Creates a User object then saves in in List (later to be DB)
     *
     * @param user
     */
    public void registerUser(User user) {

        /*VALIDATION username
        Username must be be null or empty
        always check null first because "variable.isEmpty()" creates NullPointerException
         */
        if (user.getUsername() == null || user.getUsername().isEmpty()) {
            throw new IllegalArgumentException("Username is not filled.");
        }

        /*VALIDATION email
        email address cannot be empty or null
        always check null first because  "variable.isEmpty()" NullPointerException
         */
        if (user.getEmail() == null || user.getEmail().isEmpty()) {
            throw new IllegalArgumentException("Email is not filled.");
        }

        /* VALIDATION password
        password cannot be empty or null
        always check null first because "variable.isEmpty()" creates NullPointerException
         */
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            throw new IllegalArgumentException("Password is not filled.");
        }

        /*VALIDATION: password length
        The password must be 8 characters long
         */
        if (user.getPassword().length() != 8) {
            throw new IllegalArgumentException("Password must be 8 characters long.");
        }

        /*VALIDATION accountType
        user must pick one of the enum.so if not selected personal account will be automatically asigned.
         */
        if (user.getAccountType() == null) {
            user.getAccountType();
        }

        /*VALIDATION profilePictureFilePath
        ProfilePictureFilePath msg for empty field
        always check null first because "variable.isEmpty()" creates NullPointerException

         */
        if (user.getProfilePictureFilePath() == null || user.getProfilePictureFilePath().isEmpty()) {
            throw new IllegalArgumentException("Profile picture not set.");
        }

        /*VALIDATION bio
        bio msg for when bio is null or empty
        always check null first because "variable.isEmpty()" creates NullPointerException

         */
        if (user.getBio() == null || user.getBio().isEmpty()) {
            throw new IllegalArgumentException("Bio is not set.");
        }

        /* VALIDATION: DUPLICATES
            check whether the email has been already used.
            Use the for each loop to check the email of each User object.
         */
        for (User loopUser : this.users) {
            if (loopUser.getEmail().equalsIgnoreCase(user.getEmail())) {
                throw new IllegalArgumentException("This email address already exists.Please switch email.");
            }
        }

        /* CREATE a user
        idCounter will increment by one for each new User.
         */
        User newUser = new User(idCounter++, user.getUsername(), user.getEmail(), user.getPassword(), user.getAccountType(), user.getProfilePictureFilePath(), user.getBio(), LocalDateTime.now());

        //save newUser to users List
        users.add(newUser);

        //Display successful login message
        System.out.println(newUser.getUsername() + " has been successfully registered.");

    }

    //login user
    public User loginUser(User user) {
        String email=user.getEmail();
        String password=user.getPassword();
        
        //Validate email that it is not isEmpty/null
        if(email.isEmpty()){
            throw new IllegalArgumentException("Email cannot be empty.");
        }
        
        //validate password
        if(password.isEmpty()){
            throw new IllegalArgumentException("Password cannot be empty.");
        }
        
        //access user stored in users list
        for(User userList:users){
            
            if(userList.getEmail().equalsIgnoreCase(email)){
                 
                 //check if passwords match return user
                 if (userList.getPassword().equals(password)){
                     return userList;
                 }else{
                     throw new IllegalArgumentException("Passwords do not match.");
                 }
                 
            }
                
        }
        
       throw new IllegalArgumentException("Email does not exist.");
                
       
    }

    //update Profile
    public void updateProfile() {

    }

    //return user profile
    public User getUserProfile() {
        return null;
    }

    public List<User> getAllUsers() {
        return users;
    }

}
