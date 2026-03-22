
package model_enetityclasses;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * User class represents a platform user.
 *
 * @author KGOTSO
 */
public class User {

    //instance variables
    private int userId;//i used int because on my DB i'll be using automatic increment 
    
    private String username;
    private String email;
    private String password;
    
    //use the enum AccountType for accountType
    private AccountType accountType;
    
    private String profilePictureFilePath;
    private String bio;
    private LocalDateTime dateJoined;

    //default constructor (constructor chaining)
    public User() {
        this(0,"Username not filled in.","Email addres not set.","Password not set.",AccountType.PERSONAL,"Profile picture file path not set.","Bio is not set.",LocalDateTime.now());
        
    }
    
    //parameterised constructor
    public User(int userId, String username, String email, String password, AccountType accountType, String profilePictureFilePath, String bio, LocalDateTime dateJoined) {
        setUserId(userId);
        setUsername(username);
        setEmail(email);
        setPassword(password);
        setAccountType(accountType);
        setProfilePictureFilePath(profilePictureFilePath);
        setBio(bio);
        setDateJoined(dateJoined);
    }
    
    /**Constructor for loginUserInput()
     * This constructor will allow the method to return the user email and password only
     * then it can be use to get the full obj
     * @param email
     * @param password 
     */
    public User(String email,String password){
        setEmail(email);
        setPassword(password);
    }

    //accessor and getters
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword(){
        return password;
    }
    
    public void setPassword(String password){
        this.password=password;
    }

    //using enum for accountType
    public enum AccountType{
        PERSONAL,
        BUSINESS
    }
    
    public AccountType getAccountType(){
        return accountType;
    }
    
    public void setAccountType(AccountType accountType){
        this.accountType=accountType;
    } 
    
    public String getProfilePictureFilePath(){
        return profilePictureFilePath;
    }
    
    public void setProfilePictureFilePath(String profilePictureFilePath){
        this.profilePictureFilePath=profilePictureFilePath;
    }
    
    public String getBio(){
        return bio;
    }
    
    public void setBio(String bio){
        this.bio=bio;
    }
    
    public LocalDateTime getDateJoined(){
        return dateJoined;
    }
    
    public void setDateJoined(LocalDateTime dateJoined){
        this.dateJoined=dateJoined;
    }
       
    //toString
    @Override
    public String toString(){
        return "User class { userId: " + userId +
                ", username: "+ username +
                ", email: "+ email+
                ", accountType: "+ accountType+
                ", bio: "+ bio +
                ", date joined: "+ dateJoined.format(DateTimeFormatter.ofPattern("dd/MMMM/yyyy HH:mm"))+
                ", Profile File Path: "+ profilePictureFilePath+
                ", password: "+ password+"\n";
    }
    
}
